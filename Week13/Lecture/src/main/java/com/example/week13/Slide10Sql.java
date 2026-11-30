package com.example.week13;

import java.sql.*;

public class Slide10Sql {
    public static final String SQL = """
            SELECT title, pages FROM book WHERE pages > 300 AND author_id = 1;
            SELECT title FROM book WHERE author_id = 3 OR pages > 400;
            SELECT title FROM book WHERE title LIKE 'Java%';
            SELECT title, pages FROM book WHERE pages BETWEEN 280 AND 350;
            """;

    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection(SqlShow.URL)) {
            SqlShow.runSilent(conn, Slide08Sql.SQL);
            SqlShow.run(conn, SQL);
        }
    }
}
