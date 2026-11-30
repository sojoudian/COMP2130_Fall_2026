package com.example.week13;

import java.sql.*;

public class Slide07Sql {
    public static final String SQL = """
            INSERT INTO book VALUES (6, 'Lost Book', 100, 9);
            """;

    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection(SqlShow.URL)) {
            SqlShow.runSilent(conn, Slide08Sql.SQL);
            SqlShow.table(conn, "author");
            SqlShow.table(conn, "book");
            SqlShow.run(conn, SQL);
        }
    }
}
