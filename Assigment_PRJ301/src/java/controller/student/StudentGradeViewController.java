/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.student;

import controller.auth.BaseRequiredStudentAuthenticationController;
import dal.CourseDBContext;
import dal.GradeDBContext;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import model.Course;
import model.Grade;
import model.User;

/**
 *
 * @author laptop lenovo
 */
public class StudentGradeViewController extends BaseRequiredStudentAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        int studentId = user.getStudent().getId();
        int courseId = Integer.parseInt(request.getParameter("cid"));

        GradeDBContext gradeDB = new GradeDBContext();
        ArrayList<Grade> grades = gradeDB.getGradesByStudentIdAndCourse(studentId, courseId);

        request.setAttribute("grades", grades);
        request.getRequestDispatcher("/view/student/grades.jsp").forward(request, response);
    }

}
