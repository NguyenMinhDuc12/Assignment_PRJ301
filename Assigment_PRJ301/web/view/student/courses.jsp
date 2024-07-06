<%-- 
    Document   : courses
    Created on : Jul 6, 2024, 12:48:25 AM
    Author     : laptop lenovo
--%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Your Courses</title>
</head>
<body>
    <h1>Your Courses</h1>
    <form action="grades" method="GET">
        <label for="course">Course:</label>
        <select name="cid" id="course">
            <c:forEach var="course" items="${courses}">
                <option value="${course.id}">${course.name}</option>
            </c:forEach>
        </select>
        <input type="submit" value="View Grades">
    </form>
</body>
</html>





