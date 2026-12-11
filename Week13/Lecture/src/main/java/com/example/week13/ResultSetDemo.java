package com.example.week13;

import java.sql.*;

public class ResultSetDemo {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:h2:mem:library";
        try (Connection conn = DriverManager.getConnection(url)) {
            Library.create(conn);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(
                    "SELECT title, pages FROM book WHERE pages > 300");
            while (rs.next()) {
                String title = rs.getString("title");
                int pages = rs.getInt(2);
                System.out.println(title + ": " + pages + " pages");
            }
        }
    }
}
