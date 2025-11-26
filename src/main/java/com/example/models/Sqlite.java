// Név: Bartha Levente Gábor
// Osztály: II-N 
// 2025.11.26
package com.example.models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Sqlite implements Database {

    @Override
    public Connection connect() {
        try {
            return tryConnect();
        } catch (SQLException e) {
            System.err.println("Connection error: " + e.getMessage());
            return null;   
        }
    }

    public Connection tryConnect() throws SQLException {
        String url = "jdbc:sqlite:database.sqlite";
        return DriverManager.getConnection(url);
    }
}
