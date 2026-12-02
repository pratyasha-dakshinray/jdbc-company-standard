package org.shauryax.config;

import org.shauryax.util.PropertiesUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnections {

    public static Connection getConnection() {

        Connection connection = null;
        Properties properties = PropertiesUtil.getProperties();
        String driverName = properties.getProperty("mysql.driver.name");
        String url = properties.getProperty("mysql.url");
        String userName = properties.getProperty("mysql.user.name");
        String passWord = properties.getProperty("mysql.user.password");

        try {
            Class.forName(driverName);
        } catch (ClassNotFoundException e) {
            System.out.println("Error message ClassNotFoundException: " + e.getMessage());
            throw new RuntimeException(e);
        }

        try {
            connection = DriverManager.getConnection(url, userName, passWord);
        } catch (SQLException e) {
            System.out.println("Error message SQLException: " + e.getMessage());
            throw new RuntimeException(e);
        }

        return connection;

    }

}
