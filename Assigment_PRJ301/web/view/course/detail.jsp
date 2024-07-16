<%-- 
    Document   : deltai
    Created on : Jul 16, 2024, 2:27:13 PM
    Author     : laptop lenovo
--%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Assessments for Course</title>
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/detail_style.css">
    </head>
    <body>
        <h1>Assessments for Course: ${course.name}</h1>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Weight</th>
            </tr>
            <c:forEach var="assessment" items="${assessments}">
                <tr>
                    <td>${assessment.id}</td>
                    <td>${assessment.name}</td>
                    <td>${assessment.weight}</td>
                </tr>
            </c:forEach>
        </table>
        <a href="${pageContext.request.contextPath}/course/list">Back to Courses</a>
    </body>
</html>





