
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add new travel</title>
</head>
<body>

<h1>Add new travel</h1>
<!-- HIỂN THỊ THÔNG BÁO LỖI -->
<% String err = (String) request.getAttribute("error"); %>
<% if (err != null) { %>
<div style="color: red; margin-bottom: 10px;">
    <%= err %>
</div>

<% } %>
<form action="${pageContext.request.contextPath}/travel/add" method="post">
    <p>Name: <input type="text" name="name"></p>
    <p>Country: <input type="text" name="country"></p>
    <p>Budget: <input type="number" name="budget"></p>
    <p>Visited: <input type="radio" name="visited" value="true">Yes
    <input type="radio" name="visited" value="false" checked>No</p>

    <input type="submit" value="Add new">
</form>
</body>
</html>
