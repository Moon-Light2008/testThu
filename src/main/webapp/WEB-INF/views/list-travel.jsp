<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>List travel wish</title>
</head>
<body>
<h1>List travel wish</h1>
<!-- HIỂN THỊ THÔNG BÁO THÀNH CÔNG -->
<c:if test="${not empty successMessage}">
    <div style="color: green; margin-bottom: 10px; padding: 10px; background-color: #d4edda; border: 1px solid #c3e6cb;">
         ${successMessage}
    </div>
</c:if>

<table border="1">
    <tr>
        <th>Tên</th>
        <th>Giá</th>
        <th>Trạng thái</th>
        <th>Action</th>
    </tr>

    <c:forEach items="${danhSach}" var="travel">
        <tr>
            <td>${travel.name}</td>
            <td>${travel.budget}</td>
            <td>${travel.visited}</td>
            <td>
                <a href="${pageContext.request.contextPath}/travel/detail?id=${travel.id}">Chi tiết</a>
                <a href="${pageContext.request.contextPath}/travel/add">Thêm</a>
                <a href="${pageContext.request.contextPath}/travel/edit?id=${travel.id}">Sửa</a>
                <a href="${pageContext.request.contextPath}/travel/delete?id=${travel.id}">Xóa</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
