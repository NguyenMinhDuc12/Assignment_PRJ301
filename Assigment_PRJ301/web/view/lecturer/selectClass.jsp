<%-- 
    Document   : selectClass
    Created on : Jul 14, 2024, 10:48:45 PM
    Author     : laptop lenovo
--%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Select Class</title>
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/selectClass.css">
    </head>
    <body>
        <h1>Select Class</h1>
        <form action="viewClassGrades" method="get">
            <label for="classId">Choose a class:</label>
            <select name="cid" id="classId">
                <c:forEach var="course" items="${courses}">
                    <option value="${course.id}">${course.name}</option>
                </c:forEach>
            </select>
            <button type="submit">View Grades</button>
        </form>
    </body>
</html>
