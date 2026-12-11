package com.example.week13;

import java.sql.*;

public class Library {
    public static int create(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();
        stmt.execute("CREATE TABLE author (id INT PRIMARY KEY, "
                + "name VARCHAR(40) NOT NULL)");
        stmt.execute("CREATE TABLE book (id INT PRIMARY KEY, "
                + "title VARCHAR(60) NOT NULL, pages INT, "
                + "author_id INT REFERENCES author(id))");
        stmt.executeUpdate("INSERT INTO author VALUES "
                + "(1, 'Ada Lee'), (2, 'Ben Cruz'), (3, 'Chen Wu')");
        return stmt.executeUpdate("INSERT INTO book VALUES "
                + "(1, 'Java Basics', 320, 1), "
                + "(2, 'Data Design', 410, 2), "
                + "(3, 'The SQL Book', 280, 1), "
                + "(4, 'Night Garden', 190, 3), "
                + "(5, 'Java Streams', 350, 2)");
    }
}
