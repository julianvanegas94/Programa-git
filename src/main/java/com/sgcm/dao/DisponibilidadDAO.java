package com.sgcm.dao;

import com.sgcm.util.ConexionBD;
import java.sql.*;

public class DisponibilidadDAO {
    public void crear(int medicoId, String fecha, String inicio, String fin) throws SQLException {
        String sql = "INSERT INTO disponibilidad(medico_id,fecha,hora_inicio,hora_fin) VALUES(?,?,?,?)";
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, medicoId);
            ps.setDate(2, Date.valueOf(fecha));
            ps.setTime(3, Time.valueOf(inicio + ":00"));
            ps.setTime(4, Time.valueOf(fin + ":00"));
            ps.executeUpdate();
        }
    }
}
