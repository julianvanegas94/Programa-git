package com.sgcm.dao;

import com.sgcm.model.Cita;
import com.sgcm.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {

    public boolean existeConflicto(String fecha, String hora) throws SQLException {
        String sql = "SELECT COUNT(*) FROM citas WHERE fecha=? AND hora=? AND estado='AGENDADA'";
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(fecha));
            ps.setTime(2, Time.valueOf(hora + ":00"));
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    public int crear(Cita c) throws SQLException {
        String sql = "INSERT INTO citas(paciente_id,especialidad,fecha,hora,estado) VALUES(?,?,?,?, 'AGENDADA')";
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, c.getPacienteId());
            ps.setString(2, c.getEspecialidad());
            ps.setDate(3, Date.valueOf(c.getFecha()));
            ps.setTime(4, Time.valueOf(c.getHora() + ":00"));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public List<Cita> listarPorPaciente(int pacienteId) throws SQLException {
        String sql = "SELECT id,paciente_id,especialidad,fecha,hora,estado FROM citas WHERE paciente_id=? ORDER BY fecha,hora";
        List<Cita> lista = new ArrayList<>();
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, pacienteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cita c = new Cita();
                    c.setId(rs.getInt("id"));
                    c.setPacienteId(rs.getInt("paciente_id"));
                    c.setEspecialidad(rs.getString("especialidad"));
                    c.setFecha(rs.getDate("fecha").toString());
                    c.setHora(rs.getTime("hora").toString().substring(0,5));
                    c.setEstado(rs.getString("estado"));
                    lista.add(c);
                }
            }
        }
        return lista;
    }

    public boolean cancelar(int idCita, int pacienteId) throws SQLException {
        String sql = "UPDATE citas SET estado='CANCELADA' WHERE id=? AND paciente_id=? AND estado='AGENDADA'";
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idCita);
            ps.setInt(2, pacienteId);
            return ps.executeUpdate() > 0;
        }
    }
}
