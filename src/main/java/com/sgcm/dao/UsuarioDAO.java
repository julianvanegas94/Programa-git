package com.sgcm.dao;

import com.sgcm.model.Usuario;
import com.sgcm.util.ConexionBD;
import java.sql.*;

public class UsuarioDAO {
    public Usuario autenticar(String correo, String password) throws SQLException {
        String sql = "SELECT id,nombre,correo,password,rol FROM usuarios WHERE correo=? AND password=?";
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setNombre(rs.getString("nombre"));
                    u.setCorreo(rs.getString("correo"));
                    u.setPassword(rs.getString("password"));
                    u.setRol(rs.getString("rol"));
                    return u;
                }
            }
        }
        return null;
    }

    public int crear(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuarios(nombre,correo,password,rol) VALUES(?,?,?,'PACIENTE')";
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getPassword());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }
}
