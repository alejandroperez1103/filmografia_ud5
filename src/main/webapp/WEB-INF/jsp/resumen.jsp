<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Resumen de Directores</title>
</head>
<body style="font-family: Arial, sans-serif; padding: 20px;">

<h2>Directores consultados en esta sesión:</h2>
<hr>

<!-- Recorremos la lista que guardamos en la sesión -->
<ul>
    <c:forEach var="dir" items="${sessionScope.directoresConsultados}">
        <li><strong>${dir}</strong></li>
    </c:forEach>
</ul>

<br><br>

<!-- Botón para nueva consulta (borrando sesión) -->
<c:url value="/nuevaConsulta" var="urlNueva" />
<a href="${urlNueva}"><button style="padding: 10px;">Nueva consulta (Limpiar sesión)</button></a>

&nbsp;&nbsp;

<!-- Botón para inicio -->
<c:url value="/" var="urlInicio" />
<a href="${urlInicio}"><button style="padding: 10px;">Volver al Inicio</button></a>

</body>
</html>