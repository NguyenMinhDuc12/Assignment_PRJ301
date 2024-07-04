/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller.student;

import controller.auth.BaseRequiredStudentAuthenticationController;
import dal.GradeDBContext;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import model.Grade;
import model.User;

/**
 *
 * @author laptop lenovo
 */
public class StudentGradeViewController extends BaseRequiredStudentAuthenticationController {

    @Override
       protected void doGet(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        GradeDBContext gradeDB = new GradeDBContext();
        int sid = user.getStudent().getId();
        ArrayList<Grade> grades = gradeDB.getGradesByStudentId(sid);
        request.setAttribute("grades", grades);
        request.getRequestDispatcher("../view/student/grades.jsp").forward(request, response);
    }
}