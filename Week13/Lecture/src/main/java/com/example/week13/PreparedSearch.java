package com.example.week13;

import java.sql.*;

public class PreparedSearch {
    public static void main(String[] args) throws SQLException {
        String[] inputs = {"Java Basics", "x' OR '1'='1", "Ada's Notes"};
        String url = "jdbc:h2:mem:library";
        try (Connection conn = DriverManager.getConnection(url)) {
            Library.create(conn);
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT pages FROM book WHERE title = ?");
            for (String input : inputs) {
                ps.setString(1, input);
                ResultSet rs = ps.executeQuery();
                String result = "no book";
                if (rs.next()) {
                    result = rs.getInt(1) + " pages";
                }
                System.out.println(input + ": " + result);
            }
        }
    }
}
