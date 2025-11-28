package org.example.controlador;

import org.example.modelo.ventaModel;
import java.sql.Date;
import java.sql.SQLException;

public class ventaControlador {

    public int iniciarVenta(int cliente, Date fechaSQL) throws SQLException {
        return ventaModel.iniciarVenta(cliente, fechaSQL);
    }

    public void agregarProductoAVenta(int stock,int productoId, int cantidad) {
        ventaModel.agregarProductoALaVenta(stock, cantidad, productoId);
    }

    public void finalizarVenta(int ventaId) throws SQLException{
        ventaModel.finalizarVenta(ventaId);
    }
}
