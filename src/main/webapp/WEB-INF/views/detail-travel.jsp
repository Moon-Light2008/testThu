<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Detail travel</title>
</head>
<body>
    <h1>Detail travel</h1>
<table border="1">
    <tr>
        <td>ID</td><td>${travel.id}</td>
    </tr>
    <tr>
        <td>Name</td><td>${travel.name}</td>
    </tr>
    <tr>
        <td>Country</td><td>${travel.country}</td>
    </tr>
    <tr>
        <td>Budget</td><td>${travel.budget}</td>
    </tr>
    <tr>
        <td>Visited</td><td>${travel.visited}</td>
    </tr>
</table>
</body>
</html>
