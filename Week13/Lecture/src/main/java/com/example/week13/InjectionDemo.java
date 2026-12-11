package com.example.week13;

import java.sql.*;

public class InjectionDemo {
    public static void main(String[] args) throws SQLException {
        String[] inputs = {"Java Basics", "x' OR '1'='1", "Ada's Notes"};
        String url = "jdbc:h2:mem:library";
        try (Connection conn = DriverManager.getConnection(url)) {
            Library.create(conn);
            Statement stmt = conn.createStatement();
            for (String input : inputs) {
                String sql = "SELECT title FROM book WHERE title = '"
                        + input + "'";
                System.out.println(sql);
                ResultSet rs = stmt.executeQuery(sql);
                while (rs.next()) {
                    System.out.println("  found: " + rs.getString(1));
                }
            }
        }
    }
}
