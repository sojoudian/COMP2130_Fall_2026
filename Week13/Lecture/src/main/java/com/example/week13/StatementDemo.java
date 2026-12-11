package com.example.week13;

import java.sql.*;

public class StatementDemo {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:h2:mem:library";
        try (Connection conn = DriverManager.getConnection(url)) {
            int books = Library.create(conn);
            System.out.println("Books added: " + books);
        }
    }
}
