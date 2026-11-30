package com.example.week13;

import java.sql.*;

public class Slide08Sql {
    public static final String SQL = """
            CREATE TABLE author (
                id   INT PRIMARY KEY,
                name VARCHAR(40) NOT NULL
            );
            CREATE TABLE book (
                id        INT PRIMARY KEY,
                title     VARCHAR(60) NOT NULL,
                pages     INT,
                author_id INT REFERENCES author(id)
            );
            INSERT INTO author VALUES
                (1, 'Ada Lee'), (2, 'Ben Cruz'), (3, 'Chen Wu');
            INSERT INTO book VALUES
                (1, 'Java Basics', 320, 1),
                (2, 'Data Design', 410, 2),
                (3, 'The SQL Book', 280, 1),
                (4, 'Night Garden', 190, 3),
                (5, 'Java Streams', 350, 2);
            """;

    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection(SqlShow.URL)) {
            SqlShow.run(conn, SQL);
        }
    }
}
