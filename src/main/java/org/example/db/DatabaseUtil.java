package org.example.db;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Component
public class DatabaseUtil {

    @Value("${spring.datasource.url}")
    private String url;

    @Value("${spring.datasource.username}")
    private String user;

    @Value("${spring.datasource.password}")
    private String password;

    private static DatabaseUtil instance;

    @PostConstruct
    public void init() {
        instance = this;
    }

    public static Connection getConnection() {
        try {
            System.out.println("Подключение к БД: " + instance.url);
            return DriverManager.getConnection(instance.url, instance.user, instance.password);
        } catch (SQLException e) {
            System.err.println("Ошибка подключения к базе данных: " + e.getMessage());
            return null;
        }
    }
}