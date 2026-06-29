package com.abdallah;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public static Connection getConnection()
            throws SQLException, ClassNotFoundException {

        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        

        String url =
        	    "jdbc:sqlserver://localhost:1433;" +
        	    "databaseName=StudentDB;" +
        	    "integratedSecurity=true;" +
        	    "encrypt=true;" + //////////////////
        	    "trustServerCertificate=true;";

        return DriverManager.getConnection(url);
    }
}
