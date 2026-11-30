package com.example.week13;

import java.sql.*;

public class LibraryFunctions {
    public static int bookCount(Connection conn, int authorId)
            throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
                "SELECT COUNT(*) FROM book WHERE author_id = ?");
        ps.setInt(1, authorId);
        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1);
    }

    public static void register(Connection conn) throws SQLException {
        conn.createStatement().execute("CREATE ALIAS BOOK_COUNT FOR "
                + "'com.example.week13.LibraryFunctions.bookCount'");
    }
}
