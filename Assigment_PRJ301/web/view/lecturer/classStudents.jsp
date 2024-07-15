<%-- 
    Document   : classStudents
    Created on : Jul 15, 2024, 3:51:36 PM
    Author     : laptop lenovo
--%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Class Students</title>
        <link href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
        <style>
            body {
                background-color: #f8f9fa;
            }
            .container {
                margin-top: 50px;
            }
            h1 {
                color: #343a40;
                margin-bottom: 30px;
            }
            .table {
                background-color: #ffffff;
                border: 1px solid #dee2e6;
                border-radius: 5px;
            }
            .table thead th {
                background-color: #007bff;
                color: #ffffff;
                border-color: #007bff;
            }
            .table tbody tr:nth-child(even) {
                background-color: #f2f2f2;
            }
            .table tbody tr:hover {
                background-color: #e9ecef;
            }
        </style>
    </head>
    <body>
        <div class="container">
            <h1 class="text-center my-4">Class Students</h1>
            <table class="table table-bordered">
                <thead>
                    <tr>
                        <th>Student ID</th>
                        <th>Student Name</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="student" items="${students}">
                        <tr>
                            <td>${student.id}</td>
                            <td>${student.name}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </body>
</html>
