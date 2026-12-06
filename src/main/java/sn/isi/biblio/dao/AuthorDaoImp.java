package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Author;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AuthorDaoImp implements AuthorDao<Author, Integer> {
    private DatabaseConnection db = new DatabaseConnection();
    private ResultSet rs;
    private int ok;

    @Override
    public Author save(Author aut) {
        String sql = "INSERT INTO author (last_name, first_name, nationality) VALUES (?,?,?)";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, aut.getLastName());
            db.getPstm().setString(2, aut.getFirstName());
            db.getPstm().setString(3, aut.getNationality());
            ok = db.getPstm().executeUpdate();
            if(ok > 0) {
                return aut;
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }

    @Override
    public Optional<Author> findById(Integer ID) {
        String sql = "SELECT * FROM author WHERE id = ?";
        try {
            Author author = new Author();
            db.initPrepar(sql);
            db.getPstm().setInt(1, ID);
            rs = db.getPstm().executeQuery();
            if(rs != null && rs.next()) {
                author.setLastName(rs.getString("last_name"));
                author.setFirstName(rs.getString("first_name"));
                author.setNationality(rs.getString("nationality"));
                return Optional.of(author);
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }

    @Override
    public List<Author> findAll() {
        String sql = "SELECT * FROM author";
        List<Author> authors = new ArrayList<>();
        try {
            db.initPrepar(sql);
            rs = db.executeQuery();
            while (rs != null && rs.next()) {
                Author author = new Author();
                author.setLastName(rs.getString("last_name"));
                author.setFirstName(rs.getString("first_name"));
                author.setNationality(rs.getString("nationality"));
                authors.add(author);
            }
            return authors;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }

    @Override
    public boolean update(Author entity) {
        String sql = "UPDATE author SET last_name = ?, first_name = ?, nationality = ? WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, entity.getLastName());
            db.getPstm().setString(2, entity.getFirstName());
            db.getPstm().setString(3, entity.getNationality());
            db.getPstm().setInt(4, entity.getId());
            ok = db.getPstm().executeUpdate();
            if(ok > 0) {
                return true;
            } else {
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
        String sql = "DELETE FROM author WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, ID);
            ok = db.ExecuteUpdate();
            if(ok > 0) {
                return true;
            } else  {
                return false;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }
}
