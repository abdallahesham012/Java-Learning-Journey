package com.abdallah;

public class TestConnection {
    public static void main(String[] args) {
        try {
            DatabaseConnection.getConnection();
            System.out.println("Connected to SQL Server successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
