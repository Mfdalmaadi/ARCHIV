package repository;

import db.DBConnection;
import model.*;

import java.sql.*;
import java.util.*;

public class UserRepository {

    public void save(User user, String role) throws Exception {
        String sql = "INSERT INTO users (email, password, role) VALUES (?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, user.getEmail());
            ps.setString(2, user.getPassword());
            ps.setString(3, role);
            ps.executeUpdate();
        }
    }

    public User findByEmailAndPassword(String email, String password) throws Exception {
        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                if ("ADMIN".equals(rs.getString("role")))
                    return new Admin(rs.getLong("id"), email, password);
                return new Client(rs.getLong("id"), email, password);
            }
        }
        return null;
    }

    public List<User> findAll() throws Exception {
        List<User> list = new ArrayList<>();
        String sql = "SELECT id, email, role FROM users";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                if ("ADMIN".equals(rs.getString("role")))
                    list.add(new Admin(rs.getLong("id"), rs.getString("email")));
                else
                    list.add(new Client(rs.getLong("id"), rs.getString("email")));
            }
        }
        return list;
    }

    public void delete(Long id) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps =
                     c.prepareStatement("DELETE FROM users WHERE id=?")) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }
}
