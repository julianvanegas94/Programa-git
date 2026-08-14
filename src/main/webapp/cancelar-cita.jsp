<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>SGCM - Cancelar cita</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<main class="formulario">
    <h1>Cancelar cita</h1>
    <form action="cancelarCita" method="post">
        <label>ID de la cita</label>
        <input type="number" name="idCita" min="1" required>
        <button type="submit">Confirmar cancelación</button>
    </form>
    <a href="index.jsp">Volver</a>
</main>
</body>
</html>
