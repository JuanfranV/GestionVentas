package org.example.modelo;

import org.example.JDBCUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ventaModel {

    private int id;
    private int productoId;
    private int productoCantidad;

    public ventaModel() {}

    public ventaModel(int productoId, int productoCantidad) {
        this.productoId = productoId;
        this.productoCantidad = productoCantidad;
    }

    public int getProductoId() { return productoId; }
    public int getProductoCantidad() { return productoCantidad; }

    // inicia la venta y devuelve el id generado
    public static int iniciarVenta(int clienteId, Date fechaSQL) throws SQLException {
        String sql = "INSERT INTO ventas (cliente_id, fecha, total) VALUES (?, ?, 0)";
        try (
                Connection con = JDBCUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            ps.setInt(1, clienteId);
            ps.setDate(2, fechaSQL);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    private static List<ventaModel> carrito = new ArrayList<>();

    public static void agregarProductoALaVenta(int stock, int productoId, int cantidad) {
        if (cantidad <= stock) {
            carrito.add(new ventaModel(productoId, cantidad));
        }
    }



    public static List<ventaModel> getCarrito() {
        return new ArrayList<>(carrito);
    }

    public static void finalizarVenta(int ventaId) throws SQLException {
        if (carrito.isEmpty()) return;

        double total = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            con.setAutoCommit(false);

            PreparedStatement psSelect = con.prepareStatement("SELECT precio, stock FROM productos WHERE id = ? FOR UPDATE");
            PreparedStatement psInsertDetalle = con.prepareStatement(
                    "INSERT INTO detalle_venta (venta_id, producto_id, cantidad, precio_unitario) VALUES (?, ?, ?, ?)"
            );
            PreparedStatement psUpdateProducto = con.prepareStatement("UPDATE productos SET stock = ? WHERE id = ?");

            for (ventaModel item : carrito) {
                psSelect.setInt(1, item.getProductoId());
                try (ResultSet rs = psSelect.executeQuery()) {
                    if (!rs.next()) throw new SQLException("Producto no encontrado: " + item.getProductoId());

                    double precio = rs.getDouble("precio");
                    int stockActual = rs.getInt("stock");

                    if (stockActual < item.getProductoCantidad()) {
                        throw new SQLException("Stock insuficiente para producto: " + item.getProductoId());
                    }

                    psInsertDetalle.setInt(1, ventaId);
                    psInsertDetalle.setInt(2, item.getProductoId());
                    psInsertDetalle.setInt(3, item.getProductoCantidad());
                    psInsertDetalle.setDouble(4, precio);
                    psInsertDetalle.executeUpdate();

                    psUpdateProducto.setInt(1, stockActual - item.getProductoCantidad());
                    psUpdateProducto.setInt(2, item.getProductoId());
                    psUpdateProducto.executeUpdate();

                    total += precio * item.getProductoCantidad();
                }
            }

            try (PreparedStatement psUpdateVenta = con.prepareStatement("UPDATE ventas SET total = ? WHERE id = ?")) {
                psUpdateVenta.setDouble(1, total);
                psUpdateVenta.setInt(2, ventaId);
                psUpdateVenta.executeUpdate();
            }

            con.commit();
            carrito.clear();
        } catch (SQLException ex) {
            if (con != null) con.rollback();
            throw ex;
        } finally {
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }
        }
    }
}
