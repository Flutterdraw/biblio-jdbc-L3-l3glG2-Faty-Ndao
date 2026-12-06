package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Student;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentDaoImp implements StudentDao<Student, Integer> {
    private DatabaseConnection db = new DatabaseConnection();
    private ResultSet rs;
    private int ok;

    @Override
    public Student save(Student st) {
        String sql = "INSERT INTO students (student_number, last_name, first_name, email, program, level) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, st.getStudentNumber());
            db.getPstm().setString(2, st.getLastName());
            db.getPstm().setString(3, st.getFirstName());
            db.getPstm().setString(4, st.getEmail());
            db.getPstm().setString(5, st.getProgram());
            db.getPstm().setString(6, st.getLevel());
            ok = db.ExecuteUpdate();
            if (ok == 0) {
                return null;
            } else {
                return st;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally{
            db.closeConnection();
        }
    }

    @Override
    public Optional<Student> findById(Integer ID) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, ID);
            rs = db.executeQuery();
            if (rs != null && rs.next()) {
                Student st = new Student();
                st.setId(rs.getInt("id"));
                st.setStudentNumber(rs.getString("student_number"));
                st.setLastName(rs.getString("last_name"));
                st.setFirstName(rs.getString("first_name"));
                st.setEmail(rs.getString("email"));
                st.setProgram(rs.getString("program"));
                st.setLevel(rs.getString("level"));
                return Optional.of(st);
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally{
            db.closeConnection();
        }
    }

    @Override
    public List<Student> findAll() {
        String sql = "SELECT * FROM students";
        List<Student> students = new ArrayList<>();
        try {
            db.initPrepar(sql);
            rs = db.executeQuery();
            while (rs != null && rs.next()) {
                Student st = new Student();
                st.setId(rs.getInt("id"));
                st.setStudentNumber(rs.getString("student_number"));
                st.setLastName(rs.getString("last_name"));
                st.setFirstName(rs.getString("first_name"));
                st.setEmail(rs.getString("email"));
                st.setProgram(rs.getString("program"));
                st.setLevel(rs.getString("level"));
                students.add(st);
            };
            return students;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }

    @Override
    public boolean update(Student st) {
        String sql = "UPDATE students SET student_number = ?, last_name = ?, first_name = ?, email = ?, program = ?, level = ? WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, st.getStudentNumber());
            db.getPstm().setString(2, st.getLastName());
            db.getPstm().setString(3, st.getFirstName());
            db.getPstm().setString(4, st.getEmail());
            db.getPstm().setString(5, st.getProgram());
            db.getPstm().setString(6, st.getLevel());
            db.getPstm().setInt(7, st.getId());
            ok = db.ExecuteUpdate();
            if (ok == 0) {
                return false;
            } else {
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally{
            db.closeConnection();
        }
    }

    @Override
    public boolean deleteById(Integer ID) {
        String sql = "DELETE FROM students WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, ID);
            ok = db.ExecuteUpdate();
            if (ok == 0) {
                return false;
            }  else {
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }
}
