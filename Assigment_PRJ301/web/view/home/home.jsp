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
            body {
                background: url('${pageContext.request.contextPath}/image/anhbia.jpg') no-repeat center center fixed;
                background-size: cover;
            }
            .container {
                display: flex;
                justify-content: center;
                align-items: center;
                height: 100vh;
                background: rgba(255, 255, 255, 0.8);
                border-radius: 10px;
                padding: 20px;
                width: 100%;
                max-width: 1200px;
                margin: auto;
            }
            .login {
                width: 100%;
                max-width: 400px;
            }
            h1 {
                text-align: center;
                margin-bottom: 30px;
            }
        </style>
    </head>
    <body>
        <div class="container">
            <div class="login">
                <h1>FPT University Academic Portal</h1>
                <nav>
                    <ul class="list-unstyled">
                        <li><a class="btn btn-primary btn-block mb-2" href="${pageContext.request.contextPath}/login">Login</a></li>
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
