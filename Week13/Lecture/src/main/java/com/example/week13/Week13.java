package com.example.week13;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;

public class Week13 {

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection("jdbc:h2:mem:movies")) {
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE movie (id INT PRIMARY KEY, title VARCHAR(30), "
                    + "genre VARCHAR(20), votes INT)");
            System.out.println("Table movie created");
            int rows = stmt.executeUpdate("INSERT INTO movie VALUES "
                    + "(1, 'Inception', 'Sci-Fi', 41), (2, 'Up', 'Animation', 30), "
                    + "(3, 'Coco', 'Animation', 18), (4, 'Arrival', 'Sci-Fi', 9)");
            System.out.println(rows + " rows added");
            printAll(stmt, "All movies:");
            PreparedStatement find = conn.prepareStatement(
                    "SELECT title FROM movie WHERE genre = ? AND votes > ?");
            find.setString(1, "Animation");
            find.setInt(2, 20);
            ResultSet rs = find.executeQuery();
            while (rs.next()) {
                System.out.println("Found: " + rs.getString("title"));
            }
            PreparedStatement vote = conn.prepareStatement(
                    "UPDATE movie SET votes = votes + 1 WHERE title = ?");
            String[] titles = {"Up", "Arrival", "Up", "Pan's Labyrinth"};
            for (String title : titles) {
                vote.setString(1, title);
                System.out.println("Vote for " + title + ", rows changed: " + vote.executeUpdate());
            }
            int deleted = stmt.executeUpdate("DELETE FROM movie WHERE votes < 15");
            System.out.println("Rows deleted: " + deleted);
            printAll(stmt, "After the changes:");
            stmt.execute("CREATE ALIAS GENRE_COUNT "
                    + "FOR 'com.example.week13.Week13.genreCount'");
            CallableStatement call = conn.prepareCall("{? = call GENRE_COUNT(?)}");
            call.registerOutParameter(1, Types.INTEGER);
            call.setString(2, "Animation");
            call.execute();
            System.out.println("Animation movies: " + call.getInt(1));
            CallableStatement call2 = conn.prepareCall("{call GENRE_COUNT(?)}");
            call2.setString(1, "Sci-Fi");
            ResultSet result = call2.executeQuery();
            result.next();
            System.out.println("Sci-Fi movies: " + result.getInt(1));
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    private static void printAll(Statement stmt, String heading) throws SQLException {
        System.out.println(heading);
        ResultSet rs = stmt.executeQuery("SELECT * FROM movie ORDER BY title");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + ". " + rs.getString("title") + ", "
                    + rs.getString("genre") + ", " + rs.getInt("votes") + " votes");
        }
    }

    public static int genreCount(Connection conn, String genre) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM movie WHERE genre = ?");
        ps.setString(1, genre);
        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1);
    }
}
