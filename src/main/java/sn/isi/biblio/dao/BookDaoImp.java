package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Author;
import sn.isi.biblio.model.Book;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookDaoImp implements BookDao<Book, Integer> {
    private DatabaseConnection db = new DatabaseConnection();
    private AuthorDaoImp authorDaoImp = new AuthorDaoImp();
    private CategoryDaoImp categoryDaoImp = new CategoryDaoImp();
    private ResultSet rs;
    private int ok;

    @Override
    public Book save(Book book) {
        String sql = "INSERT INTO book (isbn, title, publication_year, publisher, page_count, total_copies, available_copies, category_id, author_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, book.getIsbn());
            db.getPstm().setString(2, book.getTitle());
            db.getPstm().setInt(3, book.getPublicationYear());
            db.getPstm().setString(4, book.getPublisher());
            db.getPstm().setInt(5, book.getPageCount());
            db.getPstm().setInt(6, book.getTotalCopies());
            db.getPstm().setInt(7, book.getAvailableCopies());
            db.getPstm().setInt(8, book.getCategory().getId());
            db.getPstm().setInt(9, book.getAuthor().getId());
            ok = db.getPstm().executeUpdate();
            if (ok > 0) {
                return book;
            }  else {
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }

    @Override
    public Optional<Book> findById(Integer ID) {
        String sql = "SELECT * FROM book WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, ID);
            rs = db.getPstm().executeQuery();
            if (rs != null && rs.next()) {
                Book book = new Book();
                book.setId(ID);
                book.setTitle(rs.getString("title"));
                book.setPublicationYear(rs.getInt("publication_year"));
                book.setPublisher(rs.getString("publisher"));
                book.setPageCount(rs.getInt("page_count"));
                book.setAvailableCopies(rs.getInt("available_copies"));
                book.setAuthor(authorDaoImp.findById(rs.getInt("author_id")).orElse(null));
                book.setCategory(categoryDaoImp.findById(rs.getInt("category_id")).orElse(null));
                book.setTotalCopies(rs.getInt("total_copies"));
                return Optional.of(book);
            }
            return Optional.empty();
        } catch (SQLException e)  {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }

    @Override
    public Optional<Book> findByTitle(String keyword) {
        String sql = "SELECT * FROM book WHERE title = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, keyword);
            rs = db.getPstm().executeQuery();
            if (rs != null && rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setPublicationYear(rs.getInt("publication_year"));
                book.setPublisher(rs.getString("publisher"));
                book.setPageCount(rs.getInt("page_count"));
                book.setAvailableCopies(rs.getInt("available_copies"));
                book.setAuthor(authorDaoImp.findById(rs.getInt("author_id")).orElse(null));
                book.setCategory(categoryDaoImp.findById(rs.getInt("category_id")).orElse(null));
                book.setTotalCopies(rs.getInt("total_copies"));
                return Optional.of(book);
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Book> findAll() {
        String sql = "SELECT * FROM book";
        List<Book> books = new ArrayList<>();
        try {
            db.initPrepar(sql);
            rs = db.getPstm().executeQuery();
            while (rs != null && rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setPublicationYear(rs.getInt("publication_year"));
                book.setPublisher(rs.getString("publisher"));
                book.setPageCount(rs.getInt("page_count"));
                book.setAvailableCopies(rs.getInt("available_copies"));
                book.setAuthor(authorDaoImp.findById(rs.getInt("author_id")).orElse(null));
                book.setCategory(categoryDaoImp.findById(rs.getInt("category_id")).orElse(null));
                book.setTotalCopies(rs.getInt("total_copies"));
                books.add(book);
            }
            return books;
        } catch (SQLException e)  {
            throw new RuntimeException(e);
        } finally {
            db.closeConnection();
        }
    }

    @Override
    public boolean update(Book book) {
        String sql = "UPDATE book SET isbn = ?, title = ?, publication_year = ?, publisher = ?, page_count = ?, total_copies = ?, available_copies = ?, category_id = ?, author_id = ? WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, book.getIsbn());
            db.getPstm().setString(2, book.getTitle());
            db.getPstm().setInt(3, book.getPublicationYear());
            db.getPstm().setString(4, book.getPublisher());
            db.getPstm().setInt(5, book.getPageCount());
            db.getPstm().setInt(6, book.getTotalCopies());
            db.getPstm().setInt(7, book.getAvailableCopies());
            db.getPstm().setInt(8, book.getCategory().getId());
            db.getPstm().setInt(9, book.getAuthor().getId());
            db.getPstm().setInt(10, book.getId());
            ok = db.getPstm().executeUpdate();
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
        String sql = "DELETE FROM book WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, ID);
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
}
