package com.vti.utils;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class JdbcUtils {
    private static String url;
    private static String userName;
    private static String password;
    private static String driver;

    static {
        try{
            Properties properties = new Properties();
            InputStream inputStream = JdbcUtils.class.getClassLoader().getResourceAsStream("application.properties");
            if(inputStream == null){
                throw new Exception("Không tìm thấy file application.properties");
            }
            properties.load(inputStream);
            driver = properties.getProperty("db.driver");
            url = properties.getProperty("db.url");
            userName = properties.getProperty("db.username");
            password = properties.getProperty("db.password");
            Class.forName(driver);
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("Lỗi khi khởi tạo JdbcUltis");
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, userName, password);
    }

    public static void closeConnection(Connection connection){
        try{
            if(connection != null && !connection.isClosed()){
                connection.close();
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }
}
