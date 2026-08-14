<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>SGCM - Registro</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<main class="formulario">
    <h1>Registro de paciente</h1>
    <form action="registrarPaciente" method="post">
        <label>Nombre completo</label>
        <input type="text" name="nombre" required>

        <label>Documento</label>
        <input type="text" name="documento" required>

        <label>Correo</label>
        <input type="email" name="correo" required>

        <label>Teléfono</label>
        <input type="text" name="telefono">

        <label>Contraseña</label>
        <input type="password" name="password" required>

        <button type="submit">Registrar paciente</button>
    </form>
    <a href="index.jsp">Volver</a>
</main>
</body>
</html>
