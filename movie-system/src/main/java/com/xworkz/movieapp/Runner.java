package com.xworkz.movieapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Runner {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/matrimony";
        String userId = "root";
        String pwd = "Shashank@123";
        try {
           Connection connection= DriverManager.getConnection(url, userId, pwd);
            System.out.println(connection);
        } catch (SQLException e) {
            System.out.println(" Database not connected");
            e.printStackTrace();
        }

    }
}

