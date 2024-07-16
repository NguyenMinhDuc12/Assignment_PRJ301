<%-- 
    Document   : list
    Created on : Jul 16, 2024, 2:27:34 PM
    Author     : laptop lenovo
--%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Course List</title>
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/list_style.css">
    </head>
    <body>
        <h1>Course List</h1>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Actions</th>
            </tr>
            <c:forEach var="course" items="${courses}">
                <tr>
                    <td>${course.id}</td>
                    <td>${course.name}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/course/detail?cid=${course.id}">View Assessments</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>




