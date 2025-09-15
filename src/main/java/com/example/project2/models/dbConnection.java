package com.example.project2.models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class dbConnection {
    private static String url="jdbc:sqlite:src/main/resources/com/example/project2/DBs/gameStore.db";
    private static Connection instance;

    private dbConnection(){}

    public static synchronized Connection getInstance(){
        if (instance == null) {
            try{
                instance= DriverManager.getConnection(url);
                Statement st = instance.createStatement();
                st.execute("PRAGMA foreign_keys = ON;");
                System.out.println("DB connection was successful");

            } catch (SQLException e) {
                System.out.println("DB connection unsuccessful");
                System.out.println(e);
                throw new RuntimeException(e);
            }
        }return instance;
    }
}
