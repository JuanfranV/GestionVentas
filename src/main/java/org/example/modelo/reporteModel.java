package org.example.modelo;

import org.example.JDBCUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class reporteModel {

    private int ventaId;
    private String clienteNombre;
    private double total;
    private Date fecha;

    private String productoNombre;
    private int detalleVentaCantidad;
    private double precioUnitario;

    public reporteModel(Date fecha, String clienteNombre, String productoNombre, int detalleVentaCantidad, double total, int ventaId, double precioUnitario) {
        this.fecha = fecha;
        this.clienteNombre = clienteNombre;
        this.productoNombre = productoNombre;
        this.detalleVentaCantidad = detalleVentaCantidad;
        this.total = total;
        this.ventaId = ventaId;
        this.precioUnitario = precioUnitario;
    }

    public reporteModel(Date fecha, String clienteNombre, String productoNombre, int detalleVentaCantidad, double total) {
        this.fecha = fecha;
        this.clienteNombre = clienteNombre;
        this.productoNombre = productoNombre;
        this.detalleVentaCantidad = detalleVentaCantidad;
        this.total = total;
    }

    public reporteModel(String clienteNombre, Date fecha, double total) {
        this.clienteNombre = clienteNombre;
        this.fecha = fecha;
        this.total = total;
    }

    public reporteModel(int ventaId, String productoNombre, int detalleVentaCantidad, double precioUnitario) {
        this.ventaId = ventaId;
        this.productoNombre = productoNombre;
        this.detalleVentaCantidad = detalleVentaCantidad;
        this.precioUnitario = precioUnitario;
    }

    public reporteModel() {
    }

    public Date getFecha() { return fecha; }
    public String getClienteNombre() { return clienteNombre; }
    public String getProductoNombre() { return productoNombre; }
    public int getDetalleVentaCantidad() { return detalleVentaCantidad; }
    public double getTotal() { return total; }
    public int getVentaId() { return ventaId; }
    public double getPrecioUnitario() { return precioUnitario; }

    public static List<reporteModel> reporteVentasPorMes() throws SQLException {
        String sql = "SELECT v.fecha, c.nombre AS cliente, p.nombre AS producto, d_v.cantidad, (p.precio * d_v.cantidad) AS total FROM ventas v JOIN detalle_venta d_v ON v.id = d_v.venta_id JOIN productos p ON d_v.producto_id = p.id JOIN clientes c ON v.cliente_id = c.id WHERE v.fecha >= CURDATE() - INTERVAL 1 MONTH";
        List<reporteModel> reporte = new ArrayList<>();
        try(
                Connection con = JDBCUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ){
            while (rs.next()){
                reporte.add(new reporteModel(
                        rs.getDate("fecha"),
                        rs.getString("cliente"),
                        rs.getString("producto"),
                        rs.getInt("cantidad"),
                        rs.getDouble("total")
                ));
            }
        }
        return reporte;
    }

    public static List<reporteModel> listarVentas() throws SQLException{
        String sql = "SELECT c.nombre AS cliente, v.fecha, v.total FROM ventas v JOIN clientes c ON v.cliente_id = c.id";
        List<reporteModel> lista = new ArrayList<>();

        try(
                Connection con = JDBCUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ){
            while (rs.next()){
                lista.add(new reporteModel(
                        rs.getString("cliente"),
                        rs.getDate("fecha"),
                        rs.getDouble("total")
                ));
            }
        }
        return lista;
    }

    public static List<reporteModel> listarDetalleventa() throws SQLException{
        String sql = "SELECT d_v.venta_id AS venta, p.nombre AS producto, d_v.cantidad, d_v.precio_unitario FROM detalle_venta d_v JOIN productos p ON d_v.producto_id = p.id";
        List<reporteModel> lista = new ArrayList<>();

        try(
                Connection con = JDBCUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ){
            while (rs.next()){
                lista.add(new reporteModel(
                        rs.getInt("venta"),
                        rs.getString("producto"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precio_unitario")
                ));
            }
        }
        return lista;
    }
}
