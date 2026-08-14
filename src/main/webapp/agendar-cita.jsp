<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>SGCM - Agendar cita</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<main class="formulario">
    <h1>Agendar cita médica</h1>
    <% if (request.getAttribute("mensaje") != null) { %>
        <p class="mensaje"><%= request.getAttribute("mensaje") %></p>
    <% } %>
    <form action="cita" method="post">
        <label>Especialidad</label>
        <select name="especialidad" required>
            <option value="">Seleccione</option>
            <option>Medicina General</option>
            <option>Pediatría</option>
            <option>Odontología</option>
        </select>

        <label>Fecha</label>
        <input type="date" name="fecha" required>

        <label>Hora</label>
        <input type="time" name="hora" required>

        <button type="submit">Confirmar cita</button>
    </form>
    <a href="index.jsp">Volver</a>
</main>
</body>
</html>
