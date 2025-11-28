package org.example.modelo;

import org.example.JDBCUtil;

import java.sql.*;

public class usuarioModel {

    private int id;
    private String username;
    private String contra;

    public usuarioModel() {}

    public usuarioModel(int id, String username, String contra) {
        this.id = id;
        this.username = username;
        this.contra = contra;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getContra() { return contra; }
    public void setId(int id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setContra(String contra) { this.contra = contra; }

    public static void registrarUsuario(String username, String contra ) throws SQLException{
        String sql = "INSERT INTO usuarios (username, contraseña) VALUES (?, ?)";
        try(
                Connection con = JDBCUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, username);
            ps.setString(2, contra);
            ps.executeUpdate();
        }
    }

    public static boolean iniciarSesion(String username, String contra) throws SQLException{
        String sql = "SELECT id FROM usuarios WHERE username = ? AND contraseña = ?";

        try(
                Connection con = JDBCUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1, username);
            ps.setString(2, contra);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
