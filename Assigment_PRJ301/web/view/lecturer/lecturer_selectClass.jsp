<%-- 
    Document   : lecturer_selectClass
    Created on : Jul 15, 2024, 5:27:30 PM
    Author     : laptop lenovo
--%>

<%-- 
    Document   : lecturer_selectClass
    Created on : Jul 15, 2024, 5:27:30 PM
    Author     : laptop lenovo
--%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Select Class</title>
        <link href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container">
            <h1 class="text-center my-4">Select Class</h1>
            <form action="${pageContext.request.contextPath}/lecturer/viewClassStudents" method="get">
                <div class="form-group">
                    <label for="classId">Choose a class:</label>
                    <select name="cid" id="classId" class="form-control">
                        <c:forEach var="course" items="${courses}">
                            <option value="${course.id}">${course.name}</option>
                        </c:forEach>
                    </select>
                </div>
                <button type="submit" class="btn btn-primary">View Students</button>
            </form>
        </div>
    </body>
</html>




