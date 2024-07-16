/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Assessment;
import model.Exam;
import model.ExtendedGrade;
import model.Student;
import model.Subject;

/**
 *
 * @author laptop lenovo
 */
public class ExtendedGradeDBContext extends DBContext<ExtendedGrade> {

    public ArrayList<ExtendedGrade> getGradesByCourseAndLecturer(int courseId, int lecturerId) {
        ArrayList<ExtendedGrade> grades = new ArrayList<>();
        try {
            String sql = "SELECT g.sid, s.sname, sem.season AS semester, sub.subname AS subject_name, g.score, "
                    + "CASE WHEN g.score >= 5 THEN 'Passed' ELSE 'Failed' END AS status "
                    + "FROM grades g "
                    + "INNER JOIN students s ON g.sid = s.sid "
                    + "INNER JOIN courses c ON c.cid = g.eid "
                    + "INNER JOIN subjects sub ON sub.subid = c.subid "
                    + "INNER JOIN semester sem ON c.semid = sem.semid "
                    + "WHERE c.cid = ? AND c.lid = ?";
            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setInt(1, courseId);
            stm.setInt(2, lecturerId);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                ExtendedGrade grade = new ExtendedGrade();
                grade.setStudentId(rs.getInt("sid"));
                grade.setStudentName(rs.getString("sname"));
                grade.setSemester(rs.getString("semester"));
                grade.setSubjectName(rs.getString("subject_name"));
                grade.setScore(rs.getFloat("score"));
                grade.setStatus(rs.getString("status"));
                grades.add(grade);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ExtendedGradeDBContext.class.getName()).log(Level.SEVERE, null, ex);
        }
        return grades;
    }

    public ArrayList<ExtendedGrade> getGradesByLecturerAndCourse(int lecturerId, int courseId) {
        ArrayList<ExtendedGrade> grades = new ArrayList<>();
        try {
            String sql = "SELECT s.sid, s.sname, sem.year, sem.season AS semester, sub.subname AS subject_name, "
                    + "SUM(g.score * a.weight) AS final_score, "
                    + "CASE WHEN SUM(g.score * a.weight) >= 5 THEN 'Passed' ELSE 'Failed' END AS status "
                    + "FROM students s "
                    + "INNER JOIN students_courses sc ON s.sid = sc.sid "
                    + "INNER JOIN courses c ON sc.cid = c.cid "
                    + "INNER JOIN subjects sub ON sub.subid = c.subid "
                    + "INNER JOIN semester sem ON c.semid = sem.semid "
                    + "INNER JOIN assesments a ON sub.subid = a.subid "
                    + "INNER JOIN grades g ON g.sid = s.sid AND g.eid = a.aid "
                    + "WHERE c.cid = ? AND c.lid = ? "
                    + "GROUP BY s.sid, s.sname, sem.year, sem.season, sub.subname";

            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setInt(1, courseId);
            stm.setInt(2, lecturerId);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                ExtendedGrade grade = new ExtendedGrade();
                grade.setStudentId(rs.getInt("sid"));
                grade.setStudentName(rs.getString("sname"));
                grade.setYear(rs.getInt("year"));
                grade.setSemester(rs.getString("semester"));
                grade.setSubjectName(rs.getString("subject_name"));
                grade.setScore(rs.getFloat("final_score"));
                grade.setStatus(rs.getString("status"));
                grades.add(grade);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ExtendedGradeDBContext.class.getName()).log(Level.SEVERE, null, ex);
        }
        return grades;
    }

    @Override
    public ArrayList<ExtendedGrade> all() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public ExtendedGrade get(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void insert(ExtendedGrade model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(ExtendedGrade model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void delete(ExtendedGrade model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
