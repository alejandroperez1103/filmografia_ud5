<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Editar Película</title></head>
<body style="font-family: Arial; padding: 20px;">
    <h2>Editar Datos de la Película</h2>
    <c:url value="/guardarCambiosPelicula" var="urlGuardar" />
    <form action="${urlGuardar}" method="post">
        <input type="hidden" name="id" value="${pelicula.id}">
        <label>Título:</label><br>
        <input type="text" name="titulo" value="${pelicula.titulo}" required><br><br>
        <label>Director:</label><br>
        <input type="text" name="director" value="${pelicula.director}" required><br><br>
        <button type="submit">Guardar Cambios</button>
    </form>
</body>
</html>