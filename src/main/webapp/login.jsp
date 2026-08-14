<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>SGCM - Inicio de sesión</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<main class="formulario">
    <h1>Iniciar sesión</h1>
    <% if (request.getAttribute("mensaje") != null) { %>
        <p class="mensaje"><%= request.getAttribute("mensaje") %></p>
    <% } %>
    <form action="login" method="post">
        <label>Correo electrónico</label>
        <input type="email" name="correo" required>

        <label>Contraseña</label>
        <input type="password" name="password" required>

        <button type="submit">Ingresar</button>
    </form>
    <a href="index.jsp">Volver</a>
</main>
</body>
</html>
