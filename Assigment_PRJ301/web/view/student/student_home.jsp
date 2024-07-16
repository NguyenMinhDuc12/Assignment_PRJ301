<%-- 
    Document   : student_home
    Created on : Jul 15, 2024, 3:05:19 PM
    Author     : laptop lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Student Home</title>
        <link href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container">
            <h1 class="text-center my-4">Reports(Báo cáo)</h1>
            <div class="d-flex flex-column align-items-center">
                <a class="btn btn-primary btn-block mb-2" href="${pageContext.request.contextPath}/course/list">Show Learning Path of a Subject</a>
                <a class="btn btn-primary btn-block mb-2" href="${pageContext.request.contextPath}/student/courses">Mark Report</a>
                <a class="btn btn-primary btn-block mb-2" href="${pageContext.request.contextPath}/student/allGrades">Academic Transcript</a>               


            </div>
        </div>
    </body>
</html>
