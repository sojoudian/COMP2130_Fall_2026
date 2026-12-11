package com.example.week13;

import java.sql.*;

public class CallableDemo {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:h2:mem:library";
        try (Connection conn = DriverManager.getConnection(url)) {
            Library.create(conn);
            LibraryFunctions.register(conn);
            CallableStatement cs = conn.prepareCall(
                    "{? = call BOOK_COUNT(?)}");
            cs.registerOutParameter(1, Types.INTEGER);
            cs.setInt(2, 1);
            cs.execute();
            System.out.println("Author 1, books: " + cs.getInt(1));
            CallableStatement cs2 = conn.prepareCall(
                    "{call BOOK_COUNT(?)}");
            cs2.setInt(1, 3);
            ResultSet rs = cs2.executeQuery();
            rs.next();
            System.out.println("Author 3, books: " + rs.getInt(1));
        }
    }
}
