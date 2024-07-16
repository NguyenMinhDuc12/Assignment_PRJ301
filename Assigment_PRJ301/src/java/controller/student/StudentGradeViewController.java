/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.student;

import controller.auth.BaseRequiredStudentAuthenticationController;
import dal.AssessmentDBContext;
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
        try {
            user = (User) request.getSession().getAttribute("user");
            if (user != null && user.getStudent() != null) {
                int studentId = user.getStudent().getId();
                int courseId = Integer.parseInt(request.getParameter("cid"));

                // Logging các giá trị để kiểm tra
                System.out.println("User is not null, student ID: " + studentId);
                System.out.println("Course ID: " + courseId);

                GradeDBContext gradeDB = new GradeDBContext();
                ArrayList<Grade> grades = gradeDB.getGradesByStudentIdAndCourse(studentId, courseId);

                // Tính toán điểm cuối cùng
                float finalScore = gradeDB.calculateFinalScore(studentId, courseId);
                String status = finalScore >= 5.0 ? "Passed" : "Failed";

                request.setAttribute("grades", grades);
                request.setAttribute("finalScore", finalScore);
                request.setAttribute("status", status);
                request.getRequestDispatcher("/view/student/grades.jsp").forward(request, response);
            } else {
                System.out.println("User is null or does not have a student object.");
                response.sendRedirect("login");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
