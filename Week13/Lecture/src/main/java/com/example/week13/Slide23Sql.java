package com.example.week13;

import java.sql.*;

public class Slide23Sql {
    public static final String SQL = """
            CREATE ALIAS BOOK_COUNT
                FOR 'com.example.week13.LibraryFunctions.bookCount';
            SELECT name, BOOK_COUNT(id) AS books
            FROM author ORDER BY name;
            """;

    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection(SqlShow.URL)) {
            SqlShow.runSilent(conn, Slide08Sql.SQL);
            SqlShow.run(conn, SQL);
        }
    }
}
