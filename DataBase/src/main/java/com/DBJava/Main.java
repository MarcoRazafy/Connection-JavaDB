package com.DBJava;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class Main {

    private static final String URL = "jdbc:postgresql://localhost:5432/hei";
    private static final String USER = "postgres";
    private static final String PASSWORD = "fanevaloic";

    public static void main(String[] args) {

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.println("Connexion réussie à PostgreSQL !");

            String sql = "SELECT version()";

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                if (rs.next()) {
                    String version = rs.getString(1);
                    System.out.println("Version de PostgreSQL : " + version);
                }
            }

        } catch (SQLException e) {
            System.out.println(" Erreur de connexion : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
