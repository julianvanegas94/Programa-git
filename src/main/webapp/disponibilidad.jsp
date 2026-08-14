<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>SGCM - Disponibilidad médica</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<main class="formulario">
    <h1>Gestionar disponibilidad médica</h1>
    <% if (request.getAttribute("mensaje") != null) { %>
        <p class="mensaje"><%= request.getAttribute("mensaje") %></p>
    <% } %>
    <form action="disponibilidad" method="post">
        <label>Fecha</label>
        <input type="date" name="fecha" required>

        <label>Hora inicial</label>
        <input type="time" name="horaInicio" required>

        <label>Hora final</label>
        <input type="time" name="horaFin" required>

        <button type="submit">Guardar disponibilidad</button>
    </form>
    <a href="index.jsp">Volver</a>
</main>
</body>
</html>
