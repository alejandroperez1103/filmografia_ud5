<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Login Administradores</title>
</head>
<body style="font-family: Arial, sans-serif; padding: 20px;">

    <h2>Identificación de Administradores</h2>
    <hr>

    <!-- Esto mostrará el error ("Usuario o contraseña incorrectos") si falla el login -->
    <c:if test="${not empty errorLogin}">
        <p style="color: red; font-weight: bold;">${errorLogin}</p>
        <!-- El ejercicio pide un botón volver si hay errores -->
        <c:url value="/" var="urlVolver" />
        <a href="${urlVolver}"><button>Volver</button></a>
        <br><br>
    </c:if>

    <c:url value="/procesarLogin" var="urlLogin" />
    <form action="${urlLogin}" method="post">
        <label for="login">Login:</label>
        <input type="text" id="login" name="login" required> 
        <br><br>
        
        <label for="clave">Clave:</label>
        <input type="password" id="clave" name="clave" required>
        <br><br>
        
        <button type="submit">Entrar</button>
    </form>

    <br>
    <c:url value="/" var="urlInicio" />
    <a href="${urlInicio}">Volver al inicio</a>

</body>
</html>