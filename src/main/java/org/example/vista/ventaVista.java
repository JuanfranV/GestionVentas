package org.example.vista;

import org.example.controlador.clienteControlador;
import org.example.controlador.productoControlador;
import org.example.controlador.reporteControlador;
import org.example.controlador.ventaControlador;
import org.example.modelo.clienteModel;
import org.example.modelo.productoModel;
import org.example.modelo.reporteModel;
import org.example.modelo.ventaModel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class ventaVista extends JDialog{
    private JPanel panel1;
    private JButton iniciarVentaButton;
    private JTextField idClienteTextField;
    private JButton volverButton;
    private JTable tableProductos;
    private JTextField idProductoTextField;
    private JButton agreagarALaVentaButton;
    private JTable tableProductosFinales;
    private JButton totalButton;
    private JButton terminarVentaButton;
    private JTable tableVentas;
    private JButton actualizarVentasButton;
    private JPanel panelIniciarVenta;
    private  JButton productosButton;
    private JButton actualizarDetallesDeLasButton;
    private JTable tableClientes;
    private  JButton clientesButton;
    private JTable tableDetallesDeLasVentas;
    private JTextField cantidadTextField;
    private JScrollPane ventasScPa;
    private JScrollPane detallesVentasScPa;

    private productoControlador productoControlador = new productoControlador();
    private ventaControlador ventaControlador = new ventaControlador();
    private clienteControlador clienteControlador = new clienteControlador();
    private reporteControlador reporteControlador = new reporteControlador();
    private int ventaId = -1;


    public ventaVista(){
        setContentPane(panel1);
        setSize(800, 600);
        setLocationRelativeTo(null);
        panelIniciarVenta.setVisible(false);


        iniciarVentaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int clienteId = Integer.parseInt(idClienteTextField.getText());
                    Date fecha = Date.valueOf(LocalDate.now());
                    ventaId = ventaControlador.iniciarVenta(clienteId, fecha);
                    panelIniciarVenta.setVisible(true);
                    JOptionPane.showMessageDialog(null, "Venta iniciada #" + ventaId);
                    cargarProductos();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        agreagarALaVentaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int productoId = Integer.parseInt(idProductoTextField.getText());
                    int cantidad = Integer.parseInt(cantidadTextField.getText());
                    productoModel p = productoControlador.obtenerProducto(productoId);
                    if (p == null) { JOptionPane.showMessageDialog(null, "Producto no encontrado"); return; }
                    if (p.getStock() < cantidad) { JOptionPane.showMessageDialog(null, "Stock insuficiente"); return; }
                    ventaControlador.agregarProductoAVenta(ventaId, cantidad, productoId);
                    JOptionPane.showMessageDialog(null, "Agregado al carrito");
                    cargarCarrito();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        terminarVentaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (ventaId == -1) { JOptionPane.showMessageDialog(null, "Inicia una venta primero"); return; }
                    ventaControlador.finalizarVenta(ventaId);
                    JOptionPane.showMessageDialog(null, "Venta finalizada");
                    cargarCarrito();
                    cargarProductos();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        volverButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                menuVista menu = new menuVista();
                menu.setVisible(true);
                dispose();
            }
        });


        totalButton.addActionListener(e -> {
            double total = 0;

            for (ventaModel v : ventaModel.getCarrito()) {
                try {
                    productoModel p = productoControlador.obtenerProducto(v.getProductoId());

                    if (p == null) {
                        JOptionPane.showMessageDialog(null,
                                "Producto ID " + v.getProductoId() + " ya no existe");
                        continue;
                    }

                    total += p.getPrecio() * v.getProductoCantidad();

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }

            JOptionPane.showMessageDialog(null, "Total: Q" + total);
        });


        clientesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    DefaultTableModel modelo = new DefaultTableModel();
                    modelo.addColumn("id");
                    modelo.addColumn("nombre");
                    modelo.addColumn("correo");

                    if(clienteControlador.listarCliente() != null){
                        for(clienteModel fila : clienteControlador.listarCliente()){
                            modelo.addRow(new Object[] {
                                    fila.getId(),
                                    fila.getUsername(),
                                    fila.getCorreo()
                            });
                        }
                    }
                    tableClientes.setModel(modelo);
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        actualizarDetallesDeLasButton.addActionListener(e -> {
            try {
                DefaultTableModel modelo = new DefaultTableModel();
                modelo.addColumn("Id Venta");
                modelo.addColumn("Id Producto");
                modelo.addColumn("Cantidad");
                modelo.addColumn("Precio Unitario");

                for (reporteModel d : reporteControlador.listarDetalleVenta()) {
                    modelo.addRow(new Object[]{
                            d.getVentaId(),
                            d.getProductoNombre(),
                            d.getDetalleVentaCantidad(),
                            d.getPrecioUnitario()
                    });
                }

                tableDetallesDeLasVentas.setModel(modelo);
                panelIniciarVenta.setVisible(false);
                detallesVentasScPa.setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });


        productosButton.addActionListener(e -> {
            try {
                detallesVentasScPa.setVisible(false);
                ventasScPa.setVisible(false);
                cargarProductos();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        actualizarVentasButton.addActionListener(e -> {
            try {
                DefaultTableModel modelo = new DefaultTableModel();
                modelo.addColumn("cliente");
                modelo.addColumn("fecha");
                modelo.addColumn("total");

                for (reporteModel v : reporteControlador.listarVenta()) {
                    modelo.addRow(new Object[]{
                            v.getVentaId(), v.getClienteNombre(), v.getFecha(), v.getTotal()
                    });
                }

                tableVentas.setModel(modelo);
                panelIniciarVenta.setVisible(false);
                ventasScPa.setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });



        // initial load
        cargarProductos();
        cargarCarrito();
    }

    private void cargarProductos() {
        try {
            List<productoModel> lista = productoControlador.listarProductos();
            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("id");
            modelo.addColumn("nombre");
            modelo.addColumn("precio");
            modelo.addColumn("stock");
            for (productoModel p : lista) {
                modelo.addRow(new Object[]{p.getId(), p.getNombre(), p.getPrecio(), p.getStock()});
            }
            tableProductos.setModel(modelo);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Error al cargar productos:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );        }
    }

    private void cargarCarrito() {
        try {
            List<ventaModel> lista = ventaModel.getCarrito();
            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("Id del producto");
            modelo.addColumn("Cantidad");
            for (ventaModel v : lista) {
                modelo.addRow(new Object[]{v.getProductoId(), v.getProductoCantidad()});
            }
            tableProductosFinales.setModel(modelo);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Error al cargar el carrito:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String [] args){
        ventaVista dialog = new ventaVista();
        dialog.setVisible(true);
    }
}
