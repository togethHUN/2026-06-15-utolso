package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        System.out.println("Program start...");


        String url = "jdbc:sqlite:database.sqlite";

        
        try {
            Connection conn = DriverManager.getConnection(url);
            System.out.println("Ok");
            conn.close();
        } catch (SQLException e) {
            System.err.println("Hiba! A kapcsolódás sikertelen!");
            System.err.println(e.getMessage());
        }

        

    }
}