package utils;

public final class AppConfig {

    private static final String DEFAULT_DB_HOST = "localhost";
    private static final String DEFAULT_DB_NAME = "QuanLyCafe";

    private AppConfig() {
    }

    public static String getApplicationBaseUrl() {
        return firstNonBlank(
                System.getProperty("app.base.url"),
                System.getenv("APP_BASE_URL")
        );
    }

    public static String getJdbcUrl() {
        String explicitUrl = firstNonBlank(
                System.getProperty("db.jdbc.url"),
                System.getenv("DB_JDBC_URL")
        );
        if (explicitUrl != null) {
            return explicitUrl;
        }

        String host = firstNonBlank(
                System.getProperty("db.host"),
                System.getenv("DB_HOST"),
                DEFAULT_DB_HOST
        );

        String port = firstNonBlank(
                System.getProperty("db.port"),
                System.getenv("DB_PORT")
        );
        String databaseName = firstNonBlank(
                System.getProperty("db.name"),
                System.getenv("DB_NAME"),
                DEFAULT_DB_NAME
        );
        String instanceName = firstNonBlank(
                System.getProperty("db.instanceName"),
                System.getenv("DB_INSTANCE_NAME")
        );
        boolean encrypt = Boolean.parseBoolean(firstNonBlank(
                System.getProperty("db.encrypt"),
                System.getenv("DB_ENCRYPT"),
                "true"
        ));
        boolean trustServerCertificate = Boolean.parseBoolean(firstNonBlank(
                System.getProperty("db.trustServerCertificate"),
                System.getenv("DB_TRUST_SERVER_CERTIFICATE"),
                "false"
        ));
        String loginTimeout = firstNonBlank(
                System.getProperty("db.loginTimeout"),
                System.getenv("DB_LOGIN_TIMEOUT"),
                "30"
        );

        StringBuilder url = new StringBuilder("jdbc:sqlserver://")
                .append(host);

        if (port != null) {
            url.append(':').append(port.trim());
        } else if (instanceName == null) {
            url.append(":1433");
        }

        if (instanceName != null && !instanceName.trim().isEmpty()) {
            url.append(";instanceName=").append(instanceName.trim());
        }

        url.append(";databaseName=").append(databaseName.trim());
        url.append(";encrypt=").append(encrypt);
        url.append(";trustServerCertificate=").append(trustServerCertificate);
        url.append(";loginTimeout=").append(loginTimeout.trim());
        return url.toString();
    }

    public static String getJdbcUser() {
        return requiredSetting(
                System.getProperty("db.username"),
                System.getenv("DB_USERNAME"),
                "db.username",
                "DB_USERNAME"
        );
    }

    public static String getJdbcPassword() {
        return requiredSetting(
                System.getProperty("db.password"),
                System.getenv("DB_PASSWORD"),
                "db.password",
                "DB_PASSWORD"
        );
    }

    private static String requiredSetting(
            String systemProperty,
            String environmentVariable,
            String propertyName,
            String environmentName) {
        String value = firstNonBlank(systemProperty, environmentVariable);
        if (value == null) {
            throw new IllegalStateException(
                    "Missing database configuration. Set " + environmentName
                            + " or the " + propertyName + " system property.");
        }
        return value;
    }

    private static String firstNonBlank(String... values) {
        if (values == null) {
            return null;
        }

        for (String value : values) {
            if (value != null && !value.trim().isEmpty()) {
                return value.trim();
            }
        }

        return null;
    }
}
