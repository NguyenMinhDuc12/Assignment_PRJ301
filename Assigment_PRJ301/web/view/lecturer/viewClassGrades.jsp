<%-- 
    Document   : allExtendedGrades
    Created on : Jul 10, 2024, 1:20:49 AM
    Author     : laptop lenovo
--%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Class Grades</title>
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/classGrades.css">
        <style>
            .passed {
                color: green;
            }
            .failed {
                color: red;
            }
        </style>
    </head>
    <body>
        <h1>Total Grades For The Class</h1>
        <c:if test="${empty grades}">
            <p>No grades found for the selected class.</p>
        </c:if>
        <table>
            <tr>
                <th>Student ID</th>
                <th>Student Name</th>
                <th>Year</th>
                <th>Semester</th>
                <th>Subject Name</th>
                <th>Score</th>
                <th>Status</th>
            </tr>
            <c:forEach var="grade" items="${grades}">
                <tr>
                    <td>${grade.studentId}</td>
                    <td>${grade.studentName}</td>
                    <td>${grade.year}</td>
                    <td>${grade.semester}</td>
                    <td>${grade.subjectName}</td>
                    <td>${grade.score}</td>
                    <td class="${grade.status == 'Passed' ? 'passed' : 'failed'}">${grade.status}</td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
