<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Información General</title>
</head>
<body style="font-family: Arial, sans-serif; padding: 20px;">

    <h2>Información General de la Aplicación</h2>
    <hr>
    <p>Esta aplicación web permite consultar la filmografía de diferentes directores de cine.</p>
    <p>También cuenta con un área restringida para que los administradores puedan realizar el mantenimiento del catálogo (altas, bajas y modificaciones).</p>
    <br>

    <!-- Usamos c:url para que Spring gestione la ruta raíz correctamente -->
    <c:url value="/" var="urlInicio" />
    <a href="${urlInicio}"><button style="padding: 10px; cursor: pointer;">Volver al Inicio</button></a>

</body>
</html>