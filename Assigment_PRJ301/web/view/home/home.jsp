<%-- 
    Document   : home
    Created on : Jul 14, 2024, 11:04:05 PM
    Author     : laptop lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Home Page</title>
        <!-- Thêm liên kết đến Bootstrap CSS -->
        <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
        <style>
            .container {
                display: flex;
                justify-content: space-between;
            }
            .student, .lecturer {
                width: 45%;
            }
            h2 {
                text-align: center;
            }
        </style>
    </head>
    <body>
        <div class="container mt-5">
            <h1 class="text-center w-100">FAP FPT UNIVERSITY</h1>
            <div class="lecturer">
                <h2>Lecturer Section</h2>
                <nav>
                    <ul class="list-unstyled">
                        <li><a class="btn btn-secondary btn-block mb-2" href="${pageContext.request.contextPath}/login">Login</a></li>
                        <li><a class="btn btn-secondary btn-block mb-2" href="${pageContext.request.contextPath}/exam/lecturer">Lecturer View Exams</a></li>
                        <li><a class="btn btn-secondary btn-block mb-2" href="${pageContext.request.contextPath}/lecturer/selectClass">Select Class</a></li>
                    </ul>
                </nav>
            </div>
            <div class="student">
                <h2>Student Section</h2>
                <nav>
                    <ul class="list-unstyled">
                        <li><a class="btn btn-primary btn-block mb-2" href="${pageContext.request.contextPath}/student/courses">Student Courses</a></li>
                        <li><a class="btn btn-primary btn-block mb-2" href="${pageContext.request.contextPath}/student/allGrades">All Student Grades</a></li>
                    </ul>
                </nav>
            </div>
        </div>

        <!-- Thêm liên kết đến Bootstrap JS -->
        <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.9.2/dist/umd/popper.min.js"></script>
        <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
    </body>
</html>
