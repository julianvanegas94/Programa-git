package com.sgcm.controller;

import com.sgcm.dao.CitaDAO;
import com.sgcm.dao.PacienteDAO;
import com.sgcm.model.Cita;
import com.sgcm.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/cita")
public class CitaServlet extends HttpServlet {
    private final CitaDAO citaDAO = new CitaDAO();
    private final PacienteDAO pacienteDAO = new PacienteDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("agendar-cita.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Usuario u=(Usuario)request.getSession().getAttribute("usuario");
        if(u==null){ response.sendRedirect("login"); return; }

        String especialidad=request.getParameter("especialidad");
        String fecha=request.getParameter("fecha");
        String hora=request.getParameter("hora");

        try {
            int pacienteId=pacienteDAO.obtenerPacienteIdPorUsuario(u.getId());
            if(pacienteId==0) throw new IllegalStateException("El usuario no tiene perfil de paciente.");
            if(citaDAO.existeConflicto(fecha,hora)){
                request.setAttribute("mensaje","Ese horario ya está ocupado. Seleccione otra fecha u hora.");
            } else {
                Cita c=new Cita();
                c.setPacienteId(pacienteId);
                c.setEspecialidad(especialidad);
                c.setFecha(fecha);
                c.setHora(hora);
                int id=citaDAO.crear(c);
                request.setAttribute("mensaje","Cita #"+id+" registrada correctamente.");
            }
        } catch(Exception e) {
            request.setAttribute("mensaje","No se pudo registrar la cita: "+e.getMessage());
        }
        request.getRequestDispatcher("agendar-cita.jsp").forward(request,response);
    }
}
