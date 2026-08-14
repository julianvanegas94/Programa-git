package com.sgcm.dao;

import com.sgcm.util.ConexionBD;
import java.sql.*;

public class PacienteDAO {
    public void crear(int usuarioId, String documento, String telefono) throws SQLException {
        String sql = "INSERT INTO pacientes(usuario_id,documento,telefono) VALUES(?,?,?)";
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ps.setString(2, documento);
            ps.setString(3, telefono);
            ps.executeUpdate();
        }
    }

    public int obtenerPacienteIdPorUsuario(int usuarioId) throws SQLException {
        String sql = "SELECT id FROM pacientes WHERE usuario_id=?";
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt("id") : 0;
            }
        }
    }
}
