<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.sgcm.model.Usuario" %>
<%
Usuario usuario=(Usuario)session.getAttribute("usuario");
%>
<!DOCTYPE html><html lang="es"><head><meta charset="UTF-8"><title>SGCM</title><link rel="stylesheet" href="css/estilos.css"></head>
<body><header><h1>Sistema de Gestión de Citas Médicas</h1></header>
<main class="contenedor">
<% if(usuario!=null){ %>
<h2>Bienvenido, <%= usuario.getNombre() %></h2>
<p>Rol: <%= usuario.getRol() %></p>
<div class="menu">
<a class="boton" href="cita">Agendar cita</a>
<a class="boton" href="mis-citas">Consultar mis citas</a>
<a class="boton" href="disponibilidad">Gestionar disponibilidad</a>
<a class="boton" href="logout">Cerrar sesión</a>
</div>
<% } else { %>
<h2>Bienvenido</h2><p>Ingrese al sistema o registre un paciente.</p>
<div class="menu"><a class="boton" href="login">Iniciar sesión</a><a class="boton" href="registro.jsp">Registrar paciente</a></div>
<% } %>
</main></body></html>
