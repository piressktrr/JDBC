package org.example;

import javax.sql.rowset.JdbcRowSet;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/anime_store";
        String user = "root";
        String password = "root";
        return DriverManager.getConnection(url, user, password);


    }

    public static JdbcRowSet getJdbcRowSet() throws SQLException {
        
    }
}
