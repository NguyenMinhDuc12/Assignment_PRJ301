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
public class ViewClassGradesController extends BaseRequiredLecturerAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response, User user, Lecturer lecturer) throws ServletException, IOException {
        String courseIdParam = request.getParameter("cid");
        if (courseIdParam != null && !courseIdParam.isEmpty()) {
            int courseId = Integer.parseInt(courseIdParam);
            ExtendedGradeDBContext db = new ExtendedGradeDBContext();
            ArrayList<ExtendedGrade> grades = db.getGradesByLecturerAndCourse(lecturer.getId(), courseId);
            request.setAttribute("grades", grades);
            request.getRequestDispatcher("/view/lecturer/viewClassGrades.jsp").forward(request, response);
        } else {
            response.getWriter().println("Course ID is required.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response, User user, Lecturer lecturer) throws ServletException, IOException {
         doGet(request, response, user, lecturer);
    }

}
