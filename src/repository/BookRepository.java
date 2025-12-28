package repository;

import db.DBConnection;
import model.Book;

import java.sql.*;
import java.util.*;

public class BookRepository {

    public void save(Book b) throws Exception {
        String sql = "INSERT INTO books (title, author, quantity) VALUES (?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, b.getTitle());
            ps.setString(2, b.getAuthor());
            ps.setInt(3, b.getQuantity());
            ps.executeUpdate();
        }
    }

    public List<Book> findAll() throws Exception {
        List<Book> list = new ArrayList<>();

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM books")) {

            while (rs.next()) {
                list.add(new Book(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("quantity")
                ));
            }
        }
        return list;
    }

    public void delete(Long id) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps =
                     c.prepareStatement("DELETE FROM books WHERE id=?")) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }
    public void update(Book b) throws Exception {
        String sql = "UPDATE books SET title=?, author=?, quantity=? WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, b.getTitle());
            ps.setString(2, b.getAuthor());
            ps.setInt(3, b.getQuantity());
            ps.setLong(4, b.getId());
            ps.executeUpdate();
        }
    }

}
