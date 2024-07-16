<%-- 
    Document   : lecturer_home
    Created on : Jul 15, 2024, 3:04:55 PM
    Author     : laptop lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Lecturer Home</title>
        <link href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container">
            <h1 class="text-center my-4">Lecturer Section</h1>
            <div class="d-flex flex-column align-items-center">
                <a class="btn btn-primary btn-block mb-2" href="${pageContext.request.contextPath}/course/list">Show Learning Path of a Subject</a>
                <a class="btn btn-primary btn-block mb-2" href="${pageContext.request.contextPath}/exam/lecturer">Lecturer View Exams</a>
                <a class="btn btn-primary btn-block mb-2" href="${pageContext.request.contextPath}/lecturer/selectClass">View Grade Final Class</a>
                <a class="btn btn-primary btn-block mb-2" href="${pageContext.request.contextPath}/lecturer/viewClassStudentsAction">List Student Class</a>

            </div>
        </div>
    </body>
</html>