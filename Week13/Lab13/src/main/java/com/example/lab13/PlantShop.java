package com.example.lab13;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.Locale;

public class PlantShop {

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection("jdbc:h2:mem:shop")) {
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE plant (name VARCHAR(30) PRIMARY KEY, price DOUBLE, stock INT)");
            int rows = stmt.executeUpdate("INSERT INTO plant VALUES ('Fern', 18.00, 3), "
                    + "('Cactus', 9.99, 5), ('Aloe', 12.50, 8), ('Basil', 4.25, 20)");
            System.out.println(rows + " plants added");
            printAll(stmt);
            PreparedStatement cheap = conn.prepareStatement("SELECT name FROM plant WHERE price < ? ORDER BY name");
            cheap.setDouble(1, 10);
            ResultSet rs = cheap.executeQuery();
            while (rs.next()) {
                System.out.println("Under $10: " + rs.getString("name"));
            }
            PreparedStatement sell = conn.prepareStatement("UPDATE plant SET stock = stock - ? WHERE name = ?");
            sell.setInt(1, 2);
            sell.setString(2, "Fern");
            System.out.println("Rows changed: " + sell.executeUpdate());
            printAll(stmt);
            stmt.execute("CREATE ALIAS STOCK_VALUE FOR 'com.example.lab13.PlantShop.stockValue'");
            CallableStatement call = conn.prepareCall("{? = call STOCK_VALUE(?)}");
            call.registerOutParameter(1, Types.DOUBLE);
            call.setString(2, "Aloe");
            call.execute();
            System.out.println("Stock value of Aloe: $" + String.format(Locale.US, "%.2f", call.getDouble(1)));
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    private static void printAll(Statement stmt) throws SQLException {
        ResultSet rs = stmt.executeQuery("SELECT * FROM plant ORDER BY name");
        while (rs.next()) {
            String price = String.format(Locale.US, "%.2f", rs.getDouble("price"));
            System.out.println(rs.getString("name") + ": $" + price + ", stock " + rs.getInt("stock"));
        }
    }

    public static double stockValue(Connection conn, String name) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT price, stock FROM plant WHERE name = ?");
        ps.setString(1, name);
        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getDouble("price") * rs.getInt("stock");
    }
}
