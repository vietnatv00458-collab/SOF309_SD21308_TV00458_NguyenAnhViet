package com.poly.sof309.ui.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Tham số chạy (-D trên dòng lệnh Maven):
 *   -Dbase.url=http://localhost:8080   địa chỉ web
 *   -Dheadless=true                    Chrome ẩn (tự bật khi CI=true)
 *   -Dui.required=true                 web không chạy -> FAIL (dùng trong CI), mặc định SKIP
 *   -Dadmin.user=... -Dadmin.pass=...  tài khoản Admin cho test CRUD / đăng nhập thật
 *   -Dui.db=true                       có SQL Server thật -> chạy các test cần DB
 */
public abstract class BaseTest {

    protected static final String BASE_URL =
            System.getProperty("base.url", "http://localhost:8080").replaceAll("/+$", "");
    protected static final String ADMIN_USER = System.getProperty("admin.user", "");
    protected static final String ADMIN_PASS = System.getProperty("admin.pass", "");
    protected static final boolean DB_AVAILABLE = Boolean.getBoolean("ui.db");

    protected WebDriver driver;

    protected boolean requiresAdmin() {
        return false;
    }

    @BeforeClass(alwaysRun = true)
    public void setUpBrowser() {
        if (!isAppUp()) {
            String msg = "Web chưa chạy tại " + BASE_URL + " (hãy khởi động Tomcat).";
            if (Boolean.getBoolean("ui.required")) {
                throw new IllegalStateException(msg);
            }
            throw new SkipException(msg);
        }
        if (requiresAdmin() && (ADMIN_USER.isBlank() || ADMIN_PASS.isBlank() || !DB_AVAILABLE)) {
            throw new SkipException("Bỏ qua: cần -Dui.db=true -Dadmin.user=... -Dadmin.pass=...");
        }

        ChromeOptions options = new ChromeOptions();
        boolean headless = Boolean.getBoolean("headless")
                || Boolean.parseBoolean(System.getenv("CI"));
        if (headless) {
            options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage",
                    "--window-size=1920,1080");
        }
        driver = new ChromeDriver(options);
        if (!headless) {
            driver.manage().window().maximize();
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDownBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    private static boolean isAppUp() {
        try {
            HttpURLConnection c = (HttpURLConnection) new URL(BASE_URL + "/login").openConnection();
            c.setConnectTimeout(3000);
            c.setReadTimeout(5000);
            int code = c.getResponseCode();
            return code > 0 && code < 500;
        } catch (Exception e) {
            return false;
        }
    }
}