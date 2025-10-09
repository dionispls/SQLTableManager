package org.example;

import java.io.File;
import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class TableManager {
    private final String dbFilePath;
    private final String dbUrl;

    public TableManager(String dbFilePath) {
        this.dbFilePath = dbFilePath;
        this.dbUrl = "jdbc:sqlite:" + dbFilePath;
    }

    public void init() throws SQLException {
        DatabaseExists();
        TableExists();
    }

    private void DatabaseExists() throws SQLException {
        File dbFile = new File(dbFilePath);
        if (!dbFile.exists()) {
            Connection conn = null;
            try {
                conn = DriverManager.getConnection(dbUrl);
            } finally {
                if (conn != null) conn.close();
            }
        }
    }

    private void TableExists() throws SQLException {
        Connection conn = null;
        Statement st = null;
        try {
            conn = DriverManager.getConnection(dbUrl);
            st = conn.createStatement();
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
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    public List<Record> getAll() throws SQLException {
        String sql = "SELECT id, name, age, email, city, created_at FROM users ORDER BY id ASC";
        List<Record> result = new ArrayList<>();

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection(dbUrl);
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                result.add(new Record(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("city"),
                        rs.getString("created_at")
                ));
            }
            return result;
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        }
    }

    public Record getById(int id) throws SQLException {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            String sql = "SELECT id, name, age, email, city, created_at FROM users WHERE id = ?";
            conn = DriverManager.getConnection(dbUrl);
            ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new Record(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("city"),
                        rs.getString("created_at")
                );
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        }
        return null;
    }

    public int insert(String name, int age, String email, String city) throws SQLException {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet keys = null;

        try {
            String sql = "INSERT INTO users (name, age, email, city, created_at) VALUES (?, ?, ?, ?, ?)";
            conn = DriverManager.getConnection(dbUrl);
            ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, email);
            ps.setString(4, city);
            ps.setString(5, Instant.now().toString());
            ps.executeUpdate();

            keys = ps.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);
        } finally {
            if (keys != null) keys.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        }

        return -1;
    }

    public boolean isTableEmpty() throws SQLException {
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            String sql = "SELECT COUNT(*) AS cnt FROM users";
            conn = DriverManager.getConnection(dbUrl);
            st = conn.createStatement();
            rs = st.executeQuery(sql);
            if (rs.next()) {
                return rs.getInt("cnt") == 0;
            }
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
        return true;
    }
}
