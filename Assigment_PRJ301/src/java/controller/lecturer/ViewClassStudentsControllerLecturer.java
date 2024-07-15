/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.lecturer;

import controller.auth.BaseRequiredLecturerAuthenticationController;
import dal.StudentDBContext;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import model.Lecturer;
import model.Student;
import model.User;

/**
 *
 * @author laptop lenovo
 */
public class ViewClassStudentsControllerLecturer extends BaseRequiredLecturerAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response, User user, Lecturer lecturer) throws ServletException, IOException {
         String classIdParam = request.getParameter("cid");
        if (classIdParam != null && !classIdParam.isEmpty()) {
            try {
                int classId = Integer.parseInt(classIdParam);
                StudentDBContext studentDB = new StudentDBContext();
                ArrayList<Student> students = studentDB.getStudentsByCourseId(classId);
                request.setAttribute("students", students);
                request.getRequestDispatcher("/view/lecturer/classStudents.jsp").forward(request, response);
            } catch (NumberFormatException e) {
                response.getWriter().println("Invalid Class ID.");
            }
        } else {
            response.getWriter().println("Class ID is required.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response, User user, Lecturer lecturer) throws ServletException, IOException {
        doGet(request, response, user, lecturer);
    }

}
