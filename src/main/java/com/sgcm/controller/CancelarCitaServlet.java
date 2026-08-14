package com.sgcm.controller;

import com.sgcm.dao.CitaDAO;
import com.sgcm.dao.PacienteDAO;
import com.sgcm.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/cancelarCita")
public class CancelarCitaServlet extends HttpServlet {
    private final CitaDAO citaDAO=new CitaDAO();
    private final PacienteDAO pacienteDAO=new PacienteDAO();

    protected void doGet(HttpServletRequest request,HttpServletResponse response)
            throws ServletException,IOException {
        response.sendRedirect("mis-citas");
    }

    protected void doPost(HttpServletRequest request,HttpServletResponse response)
            throws ServletException,IOException {
        Usuario u=(Usuario)request.getSession().getAttribute("usuario");
        if(u==null){ response.sendRedirect("login"); return; }
        try{
            int pacienteId=pacienteDAO.obtenerPacienteIdPorUsuario(u.getId());
            int id=Integer.parseInt(request.getParameter("idCita"));
            boolean ok=citaDAO.cancelar(id,pacienteId);
            request.setAttribute("mensaje", ok ? "Cita cancelada correctamente." : "No se encontró la cita o ya estaba cancelada.");
        }catch(Exception e){
            request.setAttribute("mensaje","No se pudo cancelar la cita.");
        }
        request.getRequestDispatcher("mis-citas.jsp").forward(request,response);
    }
}
