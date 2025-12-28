package repository;

import db.DBConnection;
import model.Emprunt;

import java.sql.*;

public class EmpruntRepository {

    public void borrow(Emprunt e) throws Exception {
        String sql =
                "INSERT INTO emprunts (user_id, book_id, borrow_date, status) VALUES (?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, e.getUserId());
            ps.setLong(2, e.getBookId());
            ps.setDate(3, Date.valueOf(e.getBorrowDate()));
            ps.setString(4, e.getStatus().name());
            ps.executeUpdate();
        }
    }
}
