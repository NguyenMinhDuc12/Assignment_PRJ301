<%-- 
    Document   : lecturer
    Created on : Jun 27, 2024, 12:04:01 AM
    Author     : laptop lenovo
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lecturer Page</title>
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/lecturer_style.css">
    </head>
    <body>
        <div class="container">
            <c:if test="${requestScope.exams eq null}">
                <c:if test="${requestScope.courses.size() > 0}">
                    <form action="lecturer" method="POST">
                        <input type="hidden" name="lid" value="${param.lid}"/>
                        <label for="course">Course:</label>
                        <select name="cid" id="course">
                            <c:forEach items="${requestScope.courses}" var="c">
                                <option value="${c.id}">${c.name}</option>
                            </c:forEach>
                        </select>
                        <input type="submit" value="View"/>
                    </form>
                </c:if>
            </c:if>
            <c:if test="${requestScope.exams ne null}">
                <form action="take" method="GET">
                    <input type="hidden" name="cid" value="${param.cid}"/>
                    <c:forEach items="${requestScope.exams}" var="e">
                        <label class="checkbox-label">
                            <input type="checkbox" name="eid" value="${e.id}"/> 
                            ${e.assessment.name} - ${e.assessment.subject.name} - ${e.date} - ${e.duration} minutes
                        </label><br/>
                    </c:forEach>
                    <input type="submit" value="take"/>
                </form>
            </c:if>
        </div>
    </body>
</html>


