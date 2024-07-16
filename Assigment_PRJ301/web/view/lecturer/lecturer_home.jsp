<%-- 
    Document   : lecturer_home
    Created on : Jul 15, 2024, 3:04:55 PM
    Author     : laptop lenovo
--%>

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
        <style>
            body {
                font-family: Arial, sans-serif;
                background-color: #f8f9fa;
                display: flex;
                justify-content: center;
                align-items: center;
                height: 100vh;
                margin: 0;
            }
            .container {
                background-color: white;
                padding: 30px;
                border-radius: 8px;
                box-shadow: 0 0 15px rgba(0, 0, 0, 0.1);
                width: 100%;
                max-width: 600px;
            }
            .btn-custom {
                background-color: #007bff;
                color: white;
                padding: 15px;
                border-radius: 8px;
                text-align: center;
                width: 100%;
                margin-bottom: 15px;
                font-size: 18px;
                transition: background-color 0.3s;
            }
            .btn-custom:hover {
                background-color: #0056b3;
            }
            h1 {
                font-size: 2.5rem;
                color: #333;
                margin-bottom: 30px;
            }
        </style>
    </head>
    <body>
        <div class="container text-center">
            <h1>Lecturer Section</h1>
            <div>
                <a class="btn btn-custom" href="${pageContext.request.contextPath}/course/list">Show Learning Path of a Subject</a>
                <a class="btn btn-custom" href="${pageContext.request.contextPath}/exam/lecturer">Lecturer View Exams</a>
                <a class="btn btn-custom" href="${pageContext.request.contextPath}/lecturer/selectClass">View Grade Final Class</a>
                <a class="btn btn-custom" href="${pageContext.request.contextPath}/lecturer/viewClassStudentsAction">List Student Class</a>
            </div>
        </div>
    </body>
</html>
