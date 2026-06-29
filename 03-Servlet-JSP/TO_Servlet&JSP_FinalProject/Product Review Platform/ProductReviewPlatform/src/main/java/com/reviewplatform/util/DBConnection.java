package com.reviewplatform.util;

import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=ReviewDB;encrypt=false";
    private static final String USER = "sa";
    private static final String PASSWORD = "0127";
    
    public static Connection getConnection() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static void close(Connection conn) {
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
/*

*/