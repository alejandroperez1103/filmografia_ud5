<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Mantenimiento de Películas</title>
</head>
<body style="font-family: Arial, sans-serif; padding: 20px;">

    <h2>Mantenimiento de Películas</h2>
    <hr>

    <!-- Botón para dar de alta una nueva película -->
    <c:url value="/altaPelicula" var="urlAlta" />
    <a href="${urlAlta}"><button>Dar de alta nueva película</button></a>
    <br><br>

    <!-- Listado de películas -->
    <table border="1" cellpadding="8" cellspacing="0" style="width: 80%; text-align: left;">
        <tr style="background-color: #f2f2f2;">
            <th>ID</th>
            <th>Título</th>
            <th>Director</th>
            <th>Fecha</th>
            <th>Acciones</th>
        </tr>
        <c:forEach var="pelicula" items="${peliculas}">
            <tr>
                <td>${pelicula.id}</td>
                <td>${pelicula.titulo}</td>
                <td>${pelicula.director}</td>
                <td>${pelicula.fecha}</td>
                <td>
                    <!-- Botones de modificar y eliminar pasando el ID de la película -->
                    <c:url value="/modificarPelicula" var="urlModificar">
                        <c:param name="id" value="${pelicula.id}" />
                    </c:url>
                    <a href="${urlModificar}"><button>Modificar</button></a> 
                    
                    <c:url value="/eliminarPelicula" var="urlEliminar">
                        <c:param name="id" value="${pelicula.id}" />
                    </c:url>
                    <a href="${urlEliminar}"><button style="color: red;">Eliminar</button></a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <br><br>
    <!-- Botón para volver (puede ir al inicio o al panel) -->
    <c:url value="/" var="urlVolver" />
    <a href="${urlVolver}"><button style="padding: 10px;">Volver al Inicio</button></a>

</body>
</html>