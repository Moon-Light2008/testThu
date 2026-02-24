
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>Edit travel</h1>
<!-- HIỂN THỊ THÔNG BÁO LỖI -->
<% String err = (String) request.getAttribute("error"); %>
<% if (err != null) { %>
<div style="color: red; margin-bottom: 10px;">
    <%= err %>
</div>

<% } %>
<form action="${pageContext.request.contextPath}/travel/edit" method="post">
   <p>ID: <input type="number" name= "id" value="${travel.id}"></p>
    <p>Name: <input type="text" name="name" value="${travel.name}"></p>
    <p>Country: <input type="text" name="country" value="${travel.country}"></p>
    <p>Budget: <input type="number" name="budget" value="${travel.budget}"></p>
    <p>Visited: <input type="radio" name="visited" value="true"
    ${travel.visited ? "checked" : ""}>Yes
        <input type="radio" name="visited" value="false" checked
        ${!travel.visited ? "checked" : ""}>No</p>

    <input type="submit" value="update">
</form>
</body>
</html>
