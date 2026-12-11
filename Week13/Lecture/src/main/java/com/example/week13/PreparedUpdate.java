package com.example.week13;

import java.sql.*;

public class PreparedUpdate {
    public static void main(String[] args) throws SQLException {
        int[] ids = {1, 4, 9};
        int[] pages = {330, 200, 100};
        String url = "jdbc:h2:mem:library";
        try (Connection conn = DriverManager.getConnection(url)) {
            Library.create(conn);
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE book SET pages = ? WHERE id = ?");
            for (int i = 0; i < ids.length; i++) {
                ps.setInt(1, pages[i]);
                ps.setInt(2, ids[i]);
                int n = ps.executeUpdate();
                System.out.println("id " + ids[i] + ", changed: " + n);
            }
        }
    }
}
