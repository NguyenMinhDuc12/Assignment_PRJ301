/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller.student;

import controller.auth.BaseRequiredAuthenticationController;
import dal.GradeDBContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import model.Grade;
import model.User;

/**
 *
 * @author laptop lenovo
 */
public class StudentGradeViewAllController extends BaseRequiredAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response, User user, Object role) throws ServletException, IOException {
        int studentId = user.getStudent().getId();
        int courseId = Integer.parseInt(request.getParameter("cid"));
        GradeDBContext gradeDB = new GradeDBContext();
        ArrayList<Grade> grades = gradeDB.getGradesByStudentIdAndCourse(studentId, courseId);
        float finalScore = gradeDB.calculateFinalScore(studentId, courseId);
        String status = finalScore >= 5.0 ? "Passed" : "Failed";
        request.setAttribute("grades", grades);
        request.setAttribute("finalScore", finalScore);
        request.setAttribute("status", status);
        request.getRequestDispatcher("../view/student/grades.jsp").forward(request, response);
    }
}
