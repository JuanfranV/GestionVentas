package org.example.vista;

import com.formdev.flatlaf.FlatLightLaf;
import org.example.controlador.loginControlador;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class loginVista extends JDialog{
    private JPanel panel1;
    private JTextField usernameITextField;
    private JPasswordField contraITextField;
    private JTextField usernameRTextField;
    private JPasswordField contraRTextField;
    private JButton iniciarSesiónButton;
    private JButton registrarseButton;

    private loginControlador loginControlador = new loginControlador();

    public loginVista(){
        setContentPane(panel1);
        setSize(600, 450);
        setLocationRelativeTo(null);

        iniciarSesiónButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = usernameITextField.getText();
                String pass = contraITextField.getText();
                try {
                    boolean ok = loginControlador.iniciarSesion(user, pass);
                    if (ok) {
                        menuVista menu = new menuVista();
                        menu.setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });
        registrarseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = usernameRTextField.getText();
                String pass = contraRTextField.getText();
                try {
                    loginControlador.registrarUsuario(user, pass);
                    usernameRTextField.setText("");
                    contraRTextField.setText("");
                    JOptionPane.showMessageDialog(null, "Usuario registrado");
                } catch (SQLException ex){
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });
    }

    public static void main(String [] args) {
        try{
            UIManager.setLookAndFeel(new FlatLightLaf());
        }catch (Exception e){
            e.printStackTrace();
        }

        loginVista dialog = new loginVista();
        dialog.setVisible(true);

    }

}
