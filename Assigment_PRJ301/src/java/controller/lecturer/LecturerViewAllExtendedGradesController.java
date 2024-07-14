/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.lecturer;

import controller.auth.BaseRequiredLecturerAuthenticationController;
import dal.ExtendedGradeDBContext;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import model.ExtendedGrade;
import model.Lecturer;
import model.User;

/**
 *
 * @author laptop lenovo
 */
public class LecturerViewAllExtendedGradesController extends BaseRequiredLecturerAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response, User user, Lecturer lecturer) throws ServletException, IOException {
        String courseIdParam = request.getParameter("cid");
        if (courseIdParam != null && !courseIdParam.isEmpty()) {
            int courseId = Integer.parseInt(courseIdParam);
            int lecturerId = lecturer.getId(); // Lấy ID giáo viên từ phiên người dùng
            System.out.println("Course ID: " + courseId);
            System.out.println("Lecturer ID: " + lecturerId);
            ExtendedGradeDBContext db = new ExtendedGradeDBContext();
            ArrayList<ExtendedGrade> extendedGrades = db.getGradesByLecturerAndCourse(lecturerId, courseId);
            for (ExtendedGrade grade : extendedGrades) {
                System.out.println("Student ID: " + grade.getStudentId() + ", Name: " + grade.getStudentName());
            }
            request.setAttribute("extendedGrades", extendedGrades);
            request.getRequestDispatcher("../view/lecturer/allExtendedGrades.jsp").forward(request, response);
        } else {
            System.out.println("Course ID is null or empty");
            response.getWriter().println("Course ID is required.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response, User user, Lecturer lecturer)
            throws ServletException, IOException {
        doGet(request, response, user, lecturer);
    }
}
