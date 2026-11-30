package com.example.week13;

import java.sql.*;

public class Slide11Sql {
    public static final String SQL = """
            SELECT author_id FROM book ORDER BY author_id;
            SELECT DISTINCT author_id FROM book ORDER BY author_id;
            SELECT title, pages FROM book ORDER BY pages DESC;
            SELECT book.title, author.name AS writer
            FROM book JOIN author ON book.author_id = author.id
            ORDER BY author.name, book.title DESC;
            """;

    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection(SqlShow.URL)) {
            SqlShow.runSilent(conn, Slide08Sql.SQL);
            SqlShow.run(conn, SQL);
        }
    }
}
