package com.example.week13;

import java.sql.*;

public class Slide09Sql {
    public static final String SQL = """
            UPDATE book SET pages = pages + 10 WHERE author_id = 2;
            DELETE FROM book WHERE id = 4;
            """;
    public static final String NO_WHERE = """
            DELETE FROM book;
            """;

    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection(SqlShow.URL)) {
            SqlShow.runSilent(conn, Slide08Sql.SQL);
            SqlShow.run(conn, SQL);
            SqlShow.table(conn, "book");
        }
        try (Connection conn = DriverManager.getConnection(SqlShow.URL)) {
            SqlShow.runSilent(conn, Slide08Sql.SQL);
            SqlShow.run(conn, NO_WHERE);
        }
    }
}
