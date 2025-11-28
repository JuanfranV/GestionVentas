package org.example.vista;

import org.example.controlador.reporteControlador;
import org.example.modelo.reporteModel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class reporteVista extends JDialog{
    private JTable reporteTable;
    private JButton reporteDelUltimoMesButton;
    private JPanel panel1;
    private JButton volverButton;

    private reporteControlador reporteControlador = new reporteControlador();

    public reporteVista(){
        setContentPane(panel1);
        setSize(600, 400);
        setLocationRelativeTo(null);

        reporteDelUltimoMesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    java.util.List<reporteModel> lista = reporteControlador.generarReporteVentasPorMes();
                    DefaultTableModel modelo = new DefaultTableModel();
                    modelo.addColumn("fecha");
                    modelo.addColumn("cliente");
                    modelo.addColumn("producto");
                    modelo.addColumn("cantidad");
                    modelo.addColumn("total");
                    for (reporteModel r : lista) {
                        modelo.addRow(new Object[]{r.getFecha(), r.getClienteNombre(), r.getProductoNombre(), r.getDetalleVentaCantidad(), r.getTotal()});
                    }
                    reporteTable.setModel(modelo);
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
    }

    public static void main(String [] args){
        reporteVista dialog = new reporteVista();
        dialog.setVisible(true);
    }
}
