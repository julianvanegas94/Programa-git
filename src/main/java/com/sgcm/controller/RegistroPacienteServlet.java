package com.sgcm.controller;

import com.sgcm.dao.PacienteDAO;
import com.sgcm.dao.UsuarioDAO;
import com.sgcm.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/registrarPaciente")
public class RegistroPacienteServlet extends HttpServlet {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final PacienteDAO pacienteDAO = new PacienteDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("registro.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String nombre=request.getParameter("nombre");
        String documento=request.getParameter("documento");
        String correo=request.getParameter("correo");
        String telefono=request.getParameter("telefono");
        String password=request.getParameter("password");
        try {
            Usuario u = new Usuario(nombre, correo, password, "PACIENTE");
            int id = usuarioDAO.crear(u);
            pacienteDAO.crear(id, documento, telefono);
            request.setAttribute("mensaje", "Paciente registrado correctamente. Ya puede iniciar sesión.");
        } catch (Exception e) {
            request.setAttribute("mensaje", "No se pudo registrar el paciente. Verifique que el correo/documento no estén repetidos.");
        }
        request.getRequestDispatcher("registro.jsp").forward(request, response);
    }
}
