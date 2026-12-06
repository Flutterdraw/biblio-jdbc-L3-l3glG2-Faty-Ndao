package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Book;
import sn.isi.biblio.model.Loan;
import sn.isi.biblio.model.Student;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LoanDaoImp implements LoanDao<Loan, Integer> {
    private DatabaseConnection db = new DatabaseConnection();
    private StudentDao studentDao = new StudentDaoImp();
    private BookDao bookDao = new BookDaoImp();
    private ResultSet rs;
    private int ok;

    @Override
    public Loan save(Loan loan) {
        String sql = "insert into loan (student_id, book_id, loan_date, due_date, return_date, penalty) values (?, ?, ?, ?, ?, ?)";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, loan.getStudent().getId());
            db.getPstm().setInt(2, loan.getBook().getId());
            db.getPstm().setDate(3, Date.valueOf(loan.getLoanDate()));
            db.getPstm().setDate(4, Date.valueOf(loan.getDueDate()));
            db.getPstm().setDate(5, Date.valueOf(loan.getReturnDate()));
            db.getPstm().setInt(6, loan.getPenalty());
            ok = db.getPstm().executeUpdate();
            if (ok > 0) {
                return loan;
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally{
            db.closeConnection();
        }
    }

    @Override
    public Optional<Loan> findById(Integer ID) {
        String sql = "select * from loan where id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, ID);
            rs = db.executeQuery();
            if (rs != null && rs.next()) {
                Loan loan = new Loan();

                loan.setId(ID);
                loan.setStudent((Student) studentDao.findById(rs.getInt("student_id")).orElse(null));
                loan.setBook((Book) bookDao.findById(rs.getInt("book_id")).orElse(null));
                loan.setLoanDate(rs.getDate("loan_date").toLocalDate());
                loan.setDueDate(rs.getDate("due_date").toLocalDate());
                loan.setReturnDate(rs.getDate("return_date").toLocalDate());
                loan.setPenalty(rs.getInt("penalty"));

                return Optional.of(loan);
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }

    @Override
    public Optional<Loan> findOverdue() {
        String sql = "select * from loan where due_date < now()";
        try {
            db.initPrepar(sql);
            rs = db.executeQuery();
            if (rs != null && rs.next()) {
                Loan loan = new Loan();
                loan.setId(rs.getInt("id"));
                loan.setStudent((Student) studentDao.findById(rs.getInt("student_id")).orElse(null));
                loan.setBook((Book) bookDao.findById(rs.getInt("book_id")).orElse(null));
                loan.setLoanDate(rs.getDate("loan_date").toLocalDate());
                loan.setDueDate(rs.getDate("due_date").toLocalDate());
                loan.setReturnDate(rs.getDate("return_date").toLocalDate());
                loan.setPenalty(rs.getInt("penalty"));
                return Optional.of(loan);
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }

    @Override
    public List<Loan> findAll() {
        String sql = "select * from loan";
        List<Loan> loans = new ArrayList<>();
        try {
            db.initPrepar(sql);
            rs = db.executeQuery();
            while (rs != null && rs.next()) {
                Loan loan = new Loan();
                loan.setId(rs.getInt("id"));
                loan.setStudent((Student) studentDao.findById(rs.getInt("student_id")).orElse(null));
                loan.setBook((Book) bookDao.findById(rs.getInt("book_id")).orElse(null));
                loan.setLoanDate(rs.getDate("loan_date").toLocalDate());
                loan.setDueDate(rs.getDate("due_date").toLocalDate());
                loan.setReturnDate(rs.getDate("return_date").toLocalDate());
                loan.setPenalty(rs.getInt("penalty"));
                loans.add(loan);
            }
            return loans;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }

    @Override
    public boolean update(Loan loan) {
        String sql = "UPDATE loan SET student_id = ?, book_id = ?, loan_date = ?, due_date = ?, return_date = ?, penalty = ? WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, loan.getStudent().getId());
            db.getPstm().setInt(2, loan.getBook().getId());
            db.getPstm().setDate(3, Date.valueOf(loan.getLoanDate()));
            db.getPstm().setDate(4, Date.valueOf(loan.getDueDate()));
            db.getPstm().setDate(5, Date.valueOf(loan.getReturnDate()));
            db.getPstm().setInt(6, loan.getPenalty());
            db.getPstm().setInt(7, loan.getId());
            ok = db.getPstm().executeUpdate();
            if (ok > 0) {
                return true;
            }  else {
                return false;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }
    @Override
    public boolean deleteById(Integer ID) {
        String sql = "DELETE FROM loan WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, ID);
            ok = db.getPstm().executeUpdate();
            if (ok > 0) {
                return true;
            } else  {
                return false;
            }
        } catch (SQLException e)  {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }
}
