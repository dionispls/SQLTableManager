package org.example;

import org.springframework.stereotype.Component;

import java.io.File;
import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Component
public class TableManager {
    private final String dbFilePath = "data/app_database.db";
    private final String dbUrl = "jdbc:sqlite:" + dbFilePath;

    public void init() throws SQLException {
        DatabaseExists();
        TableExists();
    }

    private void DatabaseExists() throws SQLException {
        File dbFile = new File(dbFilePath);
        if (!dbFile.exists()) {
            try (Connection conn = DriverManager.getConnection(dbUrl)) {
            }
        }
    }

    private void TableExists() throws SQLException {
        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement st = conn.createStatement()) {

            String sql = """
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    age INTEGER,
                    email TEXT,
                    city TEXT,
                    created_at TEXT NOT NULL
                )
            """;
            st.execute(sql);
        }
    }

    public List<User> getAll() throws SQLException {
        List<User> result = new ArrayList<>();
        String sql = "SELECT id, name, age, email, city, created_at FROM users ORDER BY id ASC";

        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.add(new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("city"),
                        rs.getString("created_at")
                ));
            }
        }
        return result;
    }

    public User getById(int id) throws SQLException {
        String sql = "SELECT id, name, age, email, city, created_at FROM users WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("email"),
                            rs.getString("city"),
                            rs.getString("created_at")
                    );
                }
            }
        }
        return null;
    }

    public int insert(String name, int age, String email, String city) throws SQLException {
        String sql = "INSERT INTO users (name, age, email, city, created_at) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, email);
            ps.setString(4, city);
            ps.setString(5, Instant.now().toString());

            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        return -1;
    }

    public boolean isTableEmpty() throws SQLException {
        String sql = "SELECT COUNT(*) AS cnt FROM users";

        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt("cnt") == 0;
            }
        }
        return true;
    }
}
