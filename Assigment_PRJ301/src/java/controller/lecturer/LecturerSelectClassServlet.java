/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.lecturer;

import controller.auth.BaseRequiredLecturerAuthenticationController;
import dal.CourseDBContext;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import model.Course;
import model.Lecturer;
import model.User;

/**
 *
 * @author laptop lenovo
 */
public class LecturerSelectClassServlet extends BaseRequiredLecturerAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response, User user, Lecturer lecturer) throws ServletException, IOException {
        CourseDBContext courseDB = new CourseDBContext();
        ArrayList<Course> courses = courseDB.getCoursesByLecturer(lecturer.getId());
        request.setAttribute("courses", courses);
        request.getRequestDispatcher("/view/lecturer/lecturer_selectClass.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response, User user, Lecturer lecturer) throws ServletException, IOException {
        doGet(request, response, user, lecturer);
    }

}
