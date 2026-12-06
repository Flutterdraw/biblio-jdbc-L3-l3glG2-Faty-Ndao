package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Category;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CategoryDaoImp implements CategoryDao<Category, Integer> {
    private DatabaseConnection db = new DatabaseConnection();
    private ResultSet rs;
    private int ok;

    @Override
    public Category save(Category cat) {
        String sql = "INSERT INTO category (label) VALUES (?)";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, cat.getLabel());
            ok = db.ExecuteUpdate();
            if (ok > 0) {
                return cat;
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
    public Optional<Category> findById(Integer ID) {
        String sql = "SELECT * FROM category WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, ID);
            rs = db.executeQuery();
            if (rs != null && rs.next()) {
                Category category = new Category();
                category.setId(ID);
                category.setLabel(rs.getString("label"));
                return Optional.of(category);
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally{
            db.closeConnection();
        }
    }

    @Override
    public List<Category> findAll() {
        String sql = "SELECT * FROM category";
        List<Category> categories = new ArrayList<>();
        try {
            db.initPrepar(sql);
            rs =  db.executeQuery();
            while (rs != null && rs.next()) {
                Category category = new Category();
                category.setId(rs.getInt("id"));
                category.setLabel(rs.getString("label"));
                categories.add(category);
            }
            return categories;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }

    @Override
    public boolean update(Category entity) {
        String sql = "UPDATE category SET label = ? WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, entity.getLabel());
            db.getPstm().setInt(2, entity.getId());
            ok = db.ExecuteUpdate();
            if (ok > 0) {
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
        String sql = "DELETE FROM category WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, ID);
            ok = db.ExecuteUpdate();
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
}
