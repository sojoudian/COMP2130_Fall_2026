package com.example.week13;

import java.sql.*;

public class Activity3 {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:h2:mem:library";
        try (Connection conn = DriverManager.getConnection(url)) {
            Library.create(conn);
            LibraryFunctions.register(conn);
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE book SET author_id = ? WHERE pages > ?");
            ps.setInt(1, 3);
            ps.setInt(2, 300);
            System.out.println("Changed: " + ps.executeUpdate());
            CallableStatement cs = conn.prepareCall(
                    "{? = call BOOK_COUNT(?)}");
            cs.registerOutParameter(1, Types.INTEGER);
            for (int id = 1; id <= 3; id++) {
                cs.setInt(2, id);
                cs.execute();
                System.out.println("Author " + id + ": " + cs.getInt(1));
            }
        }
    }
}
