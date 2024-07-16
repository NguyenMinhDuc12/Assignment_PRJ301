/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.util.ArrayList;
import model.Student;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Course;
import model.ExtendedGrade;
import model.Lecturer;
import model.Semester;
import model.Subject;

/**
 *
 * @author laptop lenovo
 */
public class StudentDBContext extends DBContext<Student> {

    public ArrayList<Student> getStudentsByCourse(int cid) {
        ArrayList<Student> students = new ArrayList<>();
        PreparedStatement stm = null;
        try {

            String sql = "SELECT s.sid,s.sname FROM students s INNER JOIN students_courses sc ON sc.sid = s.sid\n"
                    + " INNER JOIN courses c ON c.cid = sc.cid\n"
                    + " WHERE c.cid = ?";

            stm = connection.prepareStatement(sql);
            stm.setInt(1, cid);

            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("sid"));
                s.setName(rs.getString("sname"));
                students.add(s);
            }

        } catch (SQLException ex) {
            Logger.getLogger(StudentDBContext.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (stm != null) {
                    stm.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException ex) {
                Logger.getLogger(StudentDBContext.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return students;
    }

    public ArrayList<Course> getStudentCourses(int studentId) {
        ArrayList<Course> courses = new ArrayList<>();
        PreparedStatement stm = null;
        try {
            String sql = "SELECT c.cid, c.cname FROM courses c "
                    + "INNER JOIN students_courses sc ON c.cid = sc.cid "
                    + "WHERE sc.sid = ?";
            stm = connection.prepareStatement(sql);
            stm.setInt(1, studentId);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Course course = new Course();
                course.setId(rs.getInt("cid"));
                course.setName(rs.getString("cname"));
                courses.add(course);
            }
        } catch (SQLException ex) {
            Logger.getLogger(StudentDBContext.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (stm != null) {
                    stm.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException ex) {
                Logger.getLogger(StudentDBContext.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return courses;
    }

    public ArrayList<ExtendedGrade> getAllGradesByStudent(int studentId) {
        ArrayList<ExtendedGrade> grades = new ArrayList<>();
        try {
            String sql = "SELECT s.sid, s.sname, sem.year, sem.season AS semester, sub.subname AS subject_name, "
                    + "SUM(g.score * a.weight) AS final_score, "
                    + "CASE WHEN SUM(g.score * a.weight) >= 5 THEN 'Passed' ELSE 'Failed' END AS status "
                    + "FROM students s "
                    + "INNER JOIN students_courses sc ON s.sid = sc.sid "
                    + "INNER JOIN courses c ON sc.cid = c.cid "
                    + "INNER JOIN subjects sub ON sub.subid = c.subid "
                    + "INNER JOIN assesments a ON sub.subid = a.subid "
                    + "INNER JOIN grades g ON g.sid = s.sid AND g.eid = a.aid "
                    + "INNER JOIN semester sem ON c.semid = sem.semid "
                    + "WHERE s.sid = ? "
                    + "GROUP BY s.sid, s.sname, sem.year, sem.season, sub.subname";
            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setInt(1, studentId);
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
            Logger.getLogger(StudentDBContext.class.getName()).log(Level.SEVERE, null, ex);
        }
        return grades;
    }

    public ArrayList<Student> getStudentsByCourseId(int courseId) {
        ArrayList<Student> students = new ArrayList<>();
        try {
            String sql = "SELECT s.sid, s.sname FROM students s "
                    + "INNER JOIN students_courses sc ON s.sid = sc.sid "
                    + "WHERE sc.cid = ?";
            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setInt(1, courseId);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("sid"));
                student.setName(rs.getString("sname"));
                students.add(student);
            }
        } catch (SQLException ex) {
            Logger.getLogger(StudentDBContext.class.getName()).log(Level.SEVERE, null, ex);
        }
        return students;
    }

    @Override
    public ArrayList<Student> all() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Student get(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void insert(Student model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(Student model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void delete(Student model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
