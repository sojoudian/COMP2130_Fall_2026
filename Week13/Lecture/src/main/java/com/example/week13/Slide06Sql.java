package com.example.week13;

import java.sql.*;

public class Slide06Sql {
    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection(SqlShow.URL)) {
            SqlShow.runSilent(conn, Slide08Sql.SQL);
            SqlShow.table(conn, "book");
        }
    }
}
