<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List,com.sgcm.model.Cita" %>
<!DOCTYPE html><html lang="es"><head><meta charset="UTF-8"><title>Mis citas</title><link rel="stylesheet" href="css/estilos.css"></head>
<body><main class="contenedor"><h1>Mis citas</h1>
<% if(request.getAttribute("mensaje")!=null){ %><p class="mensaje"><%=request.getAttribute("mensaje")%></p><% } %>
<%
List<Cita> citas=(List<Cita>)request.getAttribute("citas");
if(citas==null || citas.isEmpty()){
%><p>No hay citas registradas.</p><% } else { %>
<table><tr><th>ID</th><th>Especialidad</th><th>Fecha</th><th>Hora</th><th>Estado</th><th>Acción</th></tr>
<% for(Cita c:citas){ %><tr>
<td><%=c.getId()%></td><td><%=c.getEspecialidad()%></td><td><%=c.getFecha()%></td><td><%=c.getHora()%></td><td><%=c.getEstado()%></td>
<td><% if("AGENDADA".equals(c.getEstado())){ %><form action="cancelarCita" method="post"><input type="hidden" name="idCita" value="<%=c.getId()%>"><button type="submit">Cancelar</button></form><% } %></td>
</tr><% } %></table><% } %>
<a href="index.jsp">Volver al inicio</a></main></body></html>
