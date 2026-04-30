<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Cine - Inicio</title>
</head>
<body style="font-family: Arial, sans-serif; text-align: center; margin-top: 50px;">

<h1>Bienvenido a la Base de Datos de Cine</h1>
<hr style="width: 50%;">

<a href="${pageContext.request.contextPath}/info" style="text-decoration: none;">
    <button style="padding: 10px 20px; font-size: 16px; margin: 10px; cursor: pointer;">Info</button>
</a>
<br>

<a href="${pageContext.request.contextPath}/consulta" style="text-decoration: none;">
    <button style="padding: 10px 20px; font-size: 16px; margin: 10px; cursor: pointer;">Consultar directores</button>
</a>
<br>

<a href="${pageContext.request.contextPath}/login" style="text-decoration: none;">
    <button style="padding: 10px 20px; font-size: 16px; margin: 10px; cursor: pointer;">Login Administradores</button>
</a>

</body>
</html>