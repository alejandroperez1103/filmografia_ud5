<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Consultar Director</title>
</head>
<body style="font-family: Arial, sans-serif; padding: 20px;">

<h2>Consultar películas por director</h2>
<hr>

<!-- Mensaje de error si el director no existe -->
<c:if test="${not empty error}">
    <p style="color: red; font-weight: bold;">${error}</p>
</c:if>

<!-- Construimos la ruta segura apuntando al controlador -->
<c:url value="/consultar" var="urlConsulta" />

<form action="${urlConsulta}" method="post">
    <label for="director">Nombre del director:</label>
    <input type="text" id="director" name="director" required>
    <button type="submit">Consultar</button>
</form>

<br>
<!-- En Spring MVC llamamos a la ruta del controlador ("/"), NO al archivo .jsp -->
<c:url value="/" var="urlInicio" />
<a href="${urlInicio}">Volver al inicio</a>

</body>
</html>