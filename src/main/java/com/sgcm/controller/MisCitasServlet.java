package com.sgcm.controller;

import com.sgcm.dao.CitaDAO;
import com.sgcm.dao.PacienteDAO;
import com.sgcm.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/mis-citas")
public class MisCitasServlet extends HttpServlet {
    private final CitaDAO citaDAO=new CitaDAO();
    private final PacienteDAO pacienteDAO=new PacienteDAO();

    protected void doGet(HttpServletRequest request,HttpServletResponse response)
            throws ServletException,IOException {
        Usuario u=(Usuario)request.getSession().getAttribute("usuario");
        if(u==null){ response.sendRedirect("login"); return; }
        try{
            int pacienteId=pacienteDAO.obtenerPacienteIdPorUsuario(u.getId());
            request.setAttribute("citas",citaDAO.listarPorPaciente(pacienteId));
        }catch(Exception e){
            request.setAttribute("mensaje","No fue posible consultar las citas.");
        }
        request.getRequestDispatcher("mis-citas.jsp").forward(request,response);
    }
}
