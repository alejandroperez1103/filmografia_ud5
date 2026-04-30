<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Panel de Administrador</title>
</head>
<body style="font-family: Arial, sans-serif; padding: 20px;">

    <h2>Panel de Control del Administrador</h2>
    <hr>
    
    <p style="color: green;">¡Acceso concedido! Has iniciado sesión como: <strong>${usuario}</strong></p>
    <br>

    <!-- Botón 1: Mantenimiento -->
    <c:url value="/mantenimiento" var="urlMantenimiento" />
    <a href="${urlMantenimiento}"><button style="padding: 10px; cursor: pointer;">Mantenimiento de películas</button></a>
    <br><br>

    <!-- Botón 2: Registro de Administrador -->
    <c:url value="/registroAdmin" var="urlRegistro" />
    <a href="${urlRegistro}"><button style="padding: 10px; cursor: pointer;">+ Registrar Nuevo Administrador</button></a>
    <br><br>

    <!-- Botón 3: Volver al inicio (cerrando sesión) -->
    <c:url value="/logout" var="urlInicio" />
    <a href="${urlInicio}"><button style="padding: 10px; cursor: pointer;">Volver al Inicio</button></a>

</body>
</html>