package org.example.vista;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class menuVista extends JDialog{
    private JPanel panel1;
    private JButton productosButton;
    private JButton ventasButton;
    private JButton reportesButton;
    private JButton clientesButton;

    public menuVista(){
        setContentPane(panel1);
        setSize(600, 300);
        setLocationRelativeTo(null);

        productosButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                productoVistas pv = new productoVistas();
                pv.setVisible(true);
                dispose();
            }
        });
        ventasButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ventaVista vv = new ventaVista();
                vv.setVisible(true);
                dispose();
            }
        });
        reportesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reporteVista rv = new reporteVista();
                rv.setVisible(true);
                dispose();
            }
        });
        clientesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clienteVista cv = new clienteVista();
                cv.setVisible(true);
                dispose();
            }
        });
    }

}
