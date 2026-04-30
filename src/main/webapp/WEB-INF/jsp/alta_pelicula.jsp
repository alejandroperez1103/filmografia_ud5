<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Alta de Película</title>
</head>
<body style="font-family: Arial, sans-serif; padding: 20px;">

    <h2>Registrar Nueva Película</h2>
    <hr>

    <!-- Apuntamos a la ruta que creamos en PeliculaController -->
    <c:url value="/guardarCambiosPelicula" var="urlGuardar" />
    <form action="${urlGuardar}" method="post">
        
        <label>Director:</label><br>
        <input type="text" name="director" required style="width: 300px;"><br><br>

        <label>Título:</label><br>
        <input type="text" name="titulo" required style="width: 300px;"><br><br>

        <label>Fecha de Estreno:</label><br>
        <!-- Importante: el nombre debe ser 'fecha' para que el controlador lo reciba -->
        <input type="datetime-local" name="fecha" required><br><br>

        <button type="submit" style="padding: 10px 20px; cursor: pointer; background-color: #e8f5e9;">Guardar Película</button>
    </form>

    <br>
    <c:url value="/mantenimiento" var="urlMantenimiento" />
    <a href="${urlMantenimiento}"><button style="cursor: pointer;">Cancelar y volver</button></a>

</body>
</html>