/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.student;

import controller.auth.BaseRequiredStudentAuthenticationController;
import dal.StudentDBContext;
import java.io.IOException;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.ExtendedGrade;
import model.User;

/**
 *
 * @author laptop lenovo
 */
public class StudentAllGradesController extends BaseRequiredStudentAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        try {
            user = (User) request.getSession().getAttribute("user");
            if (user != null && user.getStudent() != null) {
                int studentId = user.getStudent().getId();

                // Logging các giá trị để kiểm tra
                System.out.println("User is not null, student ID: " + studentId);

                StudentDBContext db = new StudentDBContext();
                ArrayList<ExtendedGrade> grades = db.getAllGradesByStudent(studentId);

                request.setAttribute("extendedGrades", grades);
                request.getRequestDispatcher("/view/student/allExtendedGrades.jsp").forward(request, response);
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
