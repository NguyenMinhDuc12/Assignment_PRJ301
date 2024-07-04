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
import model.Grade;
import model.Student;
import model.Subject;

/**
 *
 * @author laptop lenovo
 */
public class GradeDBContext extends DBContext<Grade> {
     public ArrayList<Grade> getGradesByEids(int[] eids) {
        ArrayList<Grade> grades = new ArrayList<>();
        String sql = """
                     SELECT eid,sid,score FROM grades WHERE (1 > 2)
                     """;
        for (int eid : eids) {
            sql += " OR eid = ? ";
        }
        PreparedStatement stm = null;
        try {
            stm = connection.prepareStatement(sql);
            for (int i = 0; i < eids.length; i++) {
                stm.setInt((i + 1), eids[i]);
            }

            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Exam exam = new Exam();
                exam.setId(rs.getInt("eid"));

                Student s = new Student();
                s.setId(rs.getInt("sid"));

                Grade g = new Grade();
                g.setExam(exam);
                g.setStudent(s);
                g.setScore(rs.getFloat("score"));

                grades.add(g);
            }
        } catch (SQLException ex) {
            Logger.getLogger(GradeDBContext.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                stm.close();
                connection.close();
            } catch (SQLException ex) {
                Logger.getLogger(GradeDBContext.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return grades;
    }

    public void saveGradesByCourse(int cid, ArrayList<Grade> grades) {
        PreparedStatement stm_delete = null;
        ArrayList<PreparedStatement> stm_insests = new ArrayList<>();
        try {
            connection.setAutoCommit(false);
            
            String sql_remove_records = "DELETE FROM grades WHERE [sid] IN (SELECT [sid] FROM students_courses WHERE cid=?)";
            String sql_insert_grades = "INSERT INTO [grades]\n"
                    + "           ([eid]\n"
                    + "           ,[sid]\n"
                    + "           ,[score])\n"
                    + "     VALUES\n"
                    + "           (?\n"
                    + "           ,?\n"
                    + "           ,?)";
            
            stm_delete = connection.prepareStatement(sql_remove_records);
            stm_delete.setInt(1, cid);
            stm_delete.executeUpdate();
            
            for (Grade grade : grades) {
                PreparedStatement stm_insert = connection.prepareStatement(sql_insert_grades);
                stm_insert.setInt(1, grade.getExam().getId());
                stm_insert.setInt(2, grade.getStudent().getId());
                stm_insert.setFloat(3, grade.getScore());
                stm_insert.executeUpdate();
                stm_insests.add(stm_insert);
            }
            
            connection.commit();
        } catch (SQLException ex) {
            Logger.getLogger(GradeDBContext.class.getName()).log(Level.SEVERE, null, ex);
            try {
                connection.rollback();
            } catch (SQLException ex1) {
                Logger.getLogger(GradeDBContext.class.getName()).log(Level.SEVERE, null, ex1);
            }
        }
        finally
        {
            try {
                connection.setAutoCommit(true);
                stm_delete.close();
                for (PreparedStatement stm_insest : stm_insests) {
                    stm_insest.close();
                }
                connection.close();
            } catch (SQLException ex) {
                Logger.getLogger(GradeDBContext.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }   
    
      public ArrayList<Grade> getGradesByStudentId(int studentId) {
        ArrayList<Grade> grades = new ArrayList<>();
        PreparedStatement stm = null;
        try {
            String sql = "SELECT g.eid, g.sid, g.score, e.[from], e.duration, a.aid, a.aname, a.weight, s.subid, s.subname "
                       + "FROM grades g "
                       + "INNER JOIN exams e ON g.eid = e.eid "
                       + "INNER JOIN assesments a ON e.aid = a.aid "
                       + "INNER JOIN subjects s ON a.subid = s.subid "
                       + "WHERE g.sid = ?";
            stm = connection.prepareStatement(sql);
            stm.setInt(1, studentId);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Grade grade = new Grade();
                
                Exam exam = new Exam();
                exam.setId(rs.getInt("eid"));
                exam.setDate(rs.getTimestamp("from"));
                exam.setDuration(rs.getInt("duration"));

                Assessment assessment = new Assessment();
                assessment.setId(rs.getInt("aid"));
                assessment.setName(rs.getString("aname"));
                assessment.setWeight(rs.getFloat("weight"));

                Subject subject = new Subject();
                subject.setId(rs.getInt("subid"));
                subject.setName(rs.getString("subname"));

                assessment.setSubject(subject);
                exam.setAssessment(assessment);
                
                Student student = new Student();
                student.setId(rs.getInt("sid"));
                
                grade.setExam(exam);
                grade.setStudent(student);
                grade.setScore(rs.getFloat("score"));
                
                grades.add(grade);
            }
        } catch (SQLException ex) {
            Logger.getLogger(GradeDBContext.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (stm != null) stm.close();
                if (connection != null) connection.close();
            } catch (SQLException ex) {
                Logger.getLogger(GradeDBContext.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return grades;
    }
    @Override
    public ArrayList<Grade> all() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Grade get(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void insert(Grade model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(Grade model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void delete(Grade model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
