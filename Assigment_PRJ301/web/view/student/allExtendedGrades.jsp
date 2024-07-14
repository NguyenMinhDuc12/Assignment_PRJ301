<%-- 
    Document   : allExtendedGrades
    Created on : Jul 14, 2024, 10:37:45 PM
    Author     : laptop lenovo
--%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>All Extended Grades</title>
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/allExtendedGrades.css">
    </head>
    <body>
        <h1>All Extended Grades</h1>
        <c:if test="${empty extendedGrades}">
            <p>No grades found for the student.</p>
        </c:if>
        <table>
            <tr>
                <th>ID</th>
                <th>Year</th>
                <th>Semester</th>
                <th>Subject Name</th>
                <th>Score</th>
                <th>Status</th>
            </tr>
            <c:forEach var="grade" items="${extendedGrades}" varStatus="status">
                <tr>
                    <td>${status.index + 1}</td>
                    <td>${grade.year}</td>
                    <td>${grade.semester}</td>
                    <td>${grade.subjectName}</td>
                    <td>${grade.score}</td>
                    <td>${grade.status}</td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
