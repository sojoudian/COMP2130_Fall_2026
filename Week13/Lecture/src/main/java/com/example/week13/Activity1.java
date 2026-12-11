package com.example.week13;

import java.sql.*;

public class Activity1 {
    public static final String SQL = """
            SELECT author.name, book.title
            FROM book JOIN author ON book.author_id = author.id
            WHERE book.pages BETWEEN 190 AND 320
            ORDER BY author.name DESC, book.title DESC;
            """;

    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection(SqlShow.URL)) {
            SqlShow.runSilent(conn, Slide08Sql.SQL);
            SqlShow.run(conn, SQL);
        }
    }
}
