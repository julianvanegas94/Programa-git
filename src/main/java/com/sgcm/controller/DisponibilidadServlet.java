package com.sgcm.controller;

import com.sgcm.dao.DisponibilidadDAO;
import com.sgcm.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/disponibilidad")
public class DisponibilidadServlet extends HttpServlet {
    private final DisponibilidadDAO dao=new DisponibilidadDAO();

    protected void doGet(HttpServletRequest request,HttpServletResponse response)
            throws ServletException,IOException {
        request.getRequestDispatcher("disponibilidad.jsp").forward(request,response);
    }

    protected void doPost(HttpServletRequest request,HttpServletResponse response)
            throws ServletException,IOException {
        Usuario u=(Usuario)request.getSession().getAttribute("usuario");
        if(u==null){ response.sendRedirect("login"); return; }
        try{
            String fecha=request.getParameter("fecha");
            String inicio=request.getParameter("horaInicio");
            String fin=request.getParameter("horaFin");
            if(!inicio.isBlank() && !fin.isBlank() && inicio.compareTo(fin)>=0)
                throw new IllegalArgumentException("La hora inicial debe ser menor que la hora final.");
            dao.crear(u.getId(),fecha,inicio,fin);
            request.setAttribute("mensaje","Disponibilidad guardada correctamente.");
        }catch(Exception e){
            request.setAttribute("mensaje","No se pudo guardar la disponibilidad: "+e.getMessage());
        }
        request.getRequestDispatcher("disponibilidad.jsp").forward(request,response);
    }
}
