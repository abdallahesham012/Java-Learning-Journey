package com.reviewplatform.util;

public class TestConnection {
    public static void main(String[] args) {
        try {
        	DBConnection.getConnection();
            System.out.println("Connected to SQL Server successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
