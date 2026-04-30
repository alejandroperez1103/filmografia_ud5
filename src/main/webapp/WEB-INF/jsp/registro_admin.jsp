<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Registrar Administrador</title>
</head>
<body style="font-family: Arial, sans-serif; padding: 20px;">

    <h2>Registrar Nuevo Administrador</h2>
    <hr>

    <c:url value="/guardarAdmin" var="urlGuardar" />
    <form action="${urlGuardar}" method="post">
        <label for="login">Nuevo Login:</label>
        <input type="text" id="login" name="login" required> 
        <br><br>
        
        <label for="clave">Nueva Clave:</label>
        <input type="password" id="clave" name="clave" required>
        <br><br>
        
        <button type="submit">Registrar Usuario</button>
    </form>

    <br>
    <c:url value="/" var="urlVolver" />
    <a href="${urlVolver}"><button>Volver</button></a>

</body>
</html>