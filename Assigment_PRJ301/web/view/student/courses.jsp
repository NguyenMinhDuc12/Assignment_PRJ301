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
        
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/cource_style.css">
    </head>
    <body>
        <div class="container">
            <h1>Your Courses</h1>
            <form action="grades" method="GET">
                <div class="form-group">
                    <label for="course">Course:</label>
                    <select name="cid" id="course" class="form-control">
                        <c:forEach var="course" items="${courses}">
                            <option value="${course.id}">${course.name}</option>
                        </c:forEach>
                    </select>
                </div>
                <button type="submit" class="btn btn-primary">View Grades</button>
            </form>
        </div>
    </body>
</html>






