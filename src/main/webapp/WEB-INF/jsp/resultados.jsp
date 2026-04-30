<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Resultados de la Consulta</title>
</head>
<body style="font-family: Arial, sans-serif; padding: 20px;">

<!-- Asegúrate de que el nombre de esta variable coincida con tu Controlador -->
<h2>Películas dirigidas por: ${director}</h2>
<hr>

<table border="1" cellpadding="8" cellspacing="0" style="width: 50%; text-align: left;">
    <tr style="background-color: #f2f2f2;">
        <th>Título</th>
        <th>Fecha de Estreno</th>
    </tr>
    <!-- Asegúrate de que "peliculas" coincida con tu Controlador -->
    <c:forEach var="pelicula" items="${peliculas}">
        <tr>
            <td>${pelicula.titulo}</td>
            <td>${pelicula.fecha}</td>
        </tr>
    </c:forEach>
</table>

<br><br>

<!-- Enlaces corregidos apuntando al Controlador mediante c:url -->
<c:url value="/consulta" var="urlConsulta" />
<a href="${urlConsulta}"><button style="padding: 10px; cursor: pointer;">Realizar otra consulta</button></a>

&nbsp;&nbsp;

<c:url value="/resumen" var="urlResumen" />
<a href="${urlResumen}"><button style="padding: 10px; cursor: pointer;">Finalizar</button></a>

</body>
</html>