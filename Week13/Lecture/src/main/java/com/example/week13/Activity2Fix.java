package com.example.week13;

import java.sql.*;

public class Activity2Fix {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:h2:mem:library";
        try (Connection conn = DriverManager.getConnection(url)) {
            Library.create(conn);
            Statement stmt = conn.createStatement();
            int rows = stmt.executeUpdate(
                    "UPDATE book SET pages = 300 WHERE id = 4");
            System.out.println("Changed: " + rows);
            ResultSet rs = stmt.executeQuery(
                    "SELECT pages FROM book WHERE title = 'Night Garden'");
            rs.next();
            System.out.println("Pages: " + rs.getInt("pages"));
        }
    }
}
