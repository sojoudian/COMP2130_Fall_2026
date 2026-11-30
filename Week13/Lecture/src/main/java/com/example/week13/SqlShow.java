package com.example.week13;

import java.sql.*;
import java.util.*;

public class SqlShow {
    public static final String URL = "jdbc:h2:mem:";

    public static List<String> statements(String script) {
        List<String> list = new ArrayList<>();
        for (String part : script.split(";\\s*(\\n|$)")) {
            if (!part.isBlank()) {
                list.add(part.strip());
            }
        }
        return list;
    }

    public static void run(Connection conn, String script) {
        for (String sql : statements(script)) {
            runOne(conn, sql);
        }
    }

    public static void runSilent(Connection conn, String script) throws SQLException {
        Statement stmt = conn.createStatement();
        for (String sql : statements(script)) {
            stmt.execute(sql);
        }
    }

    public static void runOne(Connection conn, String sql) {
        try {
            Statement stmt = conn.createStatement();
            if (stmt.execute(sql)) {
                print(stmt.getResultSet());
            } else {
                System.out.println("Row count: " + stmt.getUpdateCount());
            }
        } catch (SQLException e) {
            String text = e.getMessage();
            int cut = text.indexOf("; SQL statement:");
            System.out.println("Error: " + (cut >= 0 ? text.substring(0, cut) : text));
        }
    }

    public static void print(ResultSet rs) throws SQLException {
        ResultSetMetaData md = rs.getMetaData();
        int n = md.getColumnCount();
        List<String[]> rows = new ArrayList<>();
        String[] head = new String[n];
        for (int i = 1; i <= n; i++) {
            head[i - 1] = md.getColumnLabel(i);
        }
        rows.add(head);
        while (rs.next()) {
            String[] row = new String[n];
            for (int i = 1; i <= n; i++) {
                row[i - 1] = rs.getString(i);
            }
            rows.add(row);
        }
        int[] width = new int[n];
        for (String[] row : rows) {
            for (int i = 0; i < n; i++) {
                width[i] = Math.max(width[i], row[i].length());
            }
        }
        for (String[] row : rows) {
            StringBuilder line = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (i > 0) {
                    line.append(" | ");
                }
                line.append(String.format("%-" + width[i] + "s", row[i]));
            }
            System.out.println(line.toString().stripTrailing());
        }
    }

    public static void table(Connection conn, String name) throws SQLException {
        print(conn.createStatement().executeQuery("SELECT * FROM " + name));
    }
}
