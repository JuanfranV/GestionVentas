package org.example.vista;

import org.example.controlador.productoControlador;
import org.example.modelo.productoModel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

public class productoVistas extends JDialog{
    private JTable productosTable;
    private JButton actualizarListaButton;
    private JButton menuAgregarProductoButton;
    private JButton menuEditarProductoButton;
    private JButton menuEliminarProductoButton;
    private JTextField nombreAgreTextField;
    private JPanel agregarProductoPanel;
    private JTextField precioAgreTextField;
    private JTextField existenciaAgreTextField;
    private JButton agregarProductoButton;
    private JPanel panel1;
    private JPanel editarProductoPanel;
    private JTextField nombreEditTextField;
    private JTextField precioEditTextField;
    private JTextField existenciaEditTextField;
    private JButton actualizarProductoButton;
    private JTextField idEditTextField;
    private JButton volverButton;
    private JTextField idElimTextField;
    private JButton eliminarProductoButton;
    private JPanel eliminarProductoPanel;

    private productoControlador productoControlador = new productoControlador();

    public productoVistas(){
        setContentPane(panel1);
        setSize(600, 400);
        setLocationRelativeTo(null);
        agregarProductoPanel.setVisible(false);
        editarProductoPanel.setVisible(false);
        eliminarProductoPanel.setVisible(false);

        menuEditarProductoButton.addActionListener((new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarProductoPanel.setVisible(false);
                eliminarProductoPanel.setVisible(false);
                editarProductoPanel.setVisible(true);
            }
        }));

        menuEliminarProductoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarProductoPanel.setVisible(true);
                editarProductoPanel.setVisible(false);
                agregarProductoPanel.setVisible(false);
            }
        });

        actualizarListaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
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
                    productosTable.setModel(modelo);
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        menuAgregarProductoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarProductoPanel.setVisible(true);
                editarProductoPanel.setVisible(false);
                eliminarProductoPanel.setVisible(false);
            }
        });

        agregarProductoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String nombre = nombreAgreTextField.getText();
                    double precio = Double.parseDouble(precioAgreTextField.getText());
                    int stock = Integer.parseInt(existenciaAgreTextField.getText());
                    productoControlador.agregarProducto(nombre, precio, stock);
                    nombreAgreTextField.setText("");
                    precioAgreTextField.setText("");
                    existenciaAgreTextField.setText("");
                    JOptionPane.showMessageDialog(null, "Producto agregado");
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

        eliminarProductoButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idElimTextField.getText());

                int confirm = JOptionPane.showConfirmDialog(
                        null,
                        "¿Seguro que deseas eliminar este producto?",
                        "Confirmar",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    productoControlador.eliminarProducto(id);
                    JOptionPane.showMessageDialog(null, "Producto eliminado correctamente");
                    idElimTextField.setText("");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "ID inválido");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        actualizarProductoButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idEditTextField.getText());
                String nombre = nombreEditTextField.getText();
                double precio = Double.parseDouble(precioEditTextField.getText());
                int stock = Integer.parseInt(existenciaEditTextField.getText());

                productoControlador.editarProducto(id, nombre, precio, stock); // tu función existente

                JOptionPane.showMessageDialog(null, "Producto actualizado correctamente");

                idElimTextField.setText("");
                nombreEditTextField.setText("");
                precioEditTextField.setText("");
                existenciaEditTextField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Datos inválidos");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });


    }

    public static void main(String[] args){
        productoVistas dialog = new productoVistas();
        dialog.setVisible(true);
    }
}
