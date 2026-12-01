package com.poly.sof309.config;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utils.AppConfig;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppConfigTest {

    private static final String[] PROPERTY_NAMES = {
            "db.jdbc.url",
            "db.host",
            "db.port",
            "db.name",
            "db.instanceName",
            "db.encrypt",
            "db.trustServerCertificate",
            "db.loginTimeout",
            "db.username",
            "db.password"
    };

    private final Map<String, String> originalProperties = new HashMap<>();

    @BeforeEach
    void clearDatabaseProperties() {
        for (String name : PROPERTY_NAMES) {
            originalProperties.put(name, System.getProperty(name));
            System.clearProperty(name);
        }
    }

    @AfterEach
    void restoreDatabaseProperties() {
        for (String name : PROPERTY_NAMES) {
            String originalValue = originalProperties.get(name);
            if (originalValue == null) {
                System.clearProperty(name);
            } else {
                System.setProperty(name, originalValue);
            }
        }
    }

    @Test
    void jdbcUrlUsesConfiguredSqlServerSettings() {
        System.setProperty("db.host", "sql.example.test");
        System.setProperty("db.port", "1433");
        System.setProperty("db.name", "CafeTest");
        System.setProperty("db.instanceName", "SQLEXPRESS");
        System.setProperty("db.encrypt", "true");
        System.setProperty("db.trustServerCertificate", "false");
        System.setProperty("db.loginTimeout", "10");

        assertEquals(
                "jdbc:sqlserver://sql.example.test:1433;instanceName=SQLEXPRESS;"
                        + "databaseName=CafeTest;encrypt=true;trustServerCertificate=false;"
                        + "loginTimeout=10",
                AppConfig.getJdbcUrl()
        );
    }

    @Test
    void explicitJdbcUrlTakesPrecedence() {
        System.setProperty("db.jdbc.url", "jdbc:sqlserver://db.example.test;databaseName=Cafe");
        System.setProperty("db.host", "ignored.example.test");

        assertEquals(
                "jdbc:sqlserver://db.example.test;databaseName=Cafe",
                AppConfig.getJdbcUrl()
        );
    }

    @Test
    void namedInstanceUsesSqlServerInstanceResolutionWithoutDefaultPort() {
        System.setProperty("db.host", "sql.example.test");
        System.setProperty("db.instanceName", "SQLEXPRESS");

        assertEquals(
                "jdbc:sqlserver://sql.example.test;instanceName=SQLEXPRESS;"
                        + "databaseName=QuanLyCafe;encrypt=true;trustServerCertificate=false;"
                        + "loginTimeout=30",
                AppConfig.getJdbcUrl()
        );
    }

    @Test
    void credentialsCanBeProvidedThroughSystemProperties() {
        System.setProperty("db.username", "test-user");
        System.setProperty("db.password", "test-password");

        assertEquals("test-user", AppConfig.getJdbcUser());
        assertEquals("test-password", AppConfig.getJdbcPassword());
    }
}
