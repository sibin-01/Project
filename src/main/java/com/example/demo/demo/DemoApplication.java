package com.example.demo.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
		System.out.println("hello");
		connection();
	}

	
public static void connection() {
        String url = "jdbc:mysql://localhost:3306/sample";
        String user = "root";
        String pass = "root";
        
        try (Connection con = DriverManager.getConnection(url, user, pass)) {
            if (con != null) {
                System.out.print("Connected Successfully to demo");
            }
        } catch (SQLException e) {
            System.out.print("Failed to connect demo: " + e.getMessage());
        }
    }
}


