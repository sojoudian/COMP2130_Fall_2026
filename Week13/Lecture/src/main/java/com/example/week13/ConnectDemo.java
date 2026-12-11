package com.example.week13;

import java.sql.*;

public class ConnectDemo {
    public static void main(String[] args) {
        String[] urls = {"jdbc:h2:mem:library", "jdbc:h3:mem:library"};
        for (String url : urls) {
            try (Connection conn = DriverManager.getConnection(url)) {
                System.out.println("Connected to " + url);
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
