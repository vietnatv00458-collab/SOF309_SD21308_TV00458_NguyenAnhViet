package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.LoginPage;
import com.poly.sof309.ui.pages.RegisterPage;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void openLoginPage() {
        if (driver == null) {
            throw new SkipException("Chưa có trình duyệt (web chưa chạy ở " + BASE_URL + ")");
        }
        loginPage = new LoginPage(driver, BASE_URL).open();
    }

    @Test(groups = "smoke", description = "Trang đăng nhập hiển thị đủ ô nhập và nút")
    public void loginPageLoads() {
        Assert.assertTrue(loginPage.isLoaded(), "Phải thấy ô loginId, password và nút Đăng nhập");
        Assert.assertTrue(loginPage.getTitle().contains("Đăng nhập"), "Title phải chứa 'Đăng nhập'");
        Assert.assertTrue(loginPage.getHeading().toUpperCase().contains("ĐĂNG NHẬP"));
        Assert.assertTrue(loginPage.isForgotPasswordLinkVisible());
    }

    @Test(groups = "smoke", dependsOnMethods = "loginPageLoads",
            description = "Bấm 'Đăng ký khách hàng' -> sang trang đăng ký")
    public void registerLinkOpensRegisterPage() {
        RegisterPage registerPage = loginPage.clickRegisterLink();
        registerPage.waitForUrlContains("/register");
        Assert.assertTrue(registerPage.isLoaded());
    }

    @DataProvider(name = "invalidAccounts")
    public Object[][] invalidAccounts() {
        return new Object[][]{
                {"khongtontai01", "saiMatKhau1"},
                {"0999999999", "246810"},
                {"admin01", "wrong-password"},
                {"' OR 1=1 --", "x"},
                {"<script>alert(1)</script>", "abc123"}
        };
    }

    @Test(groups = "regression", dataProvider = "invalidAccounts",
            description = "Sai thông tin -> báo lỗi và ở lại trang /login")
    public void loginWithInvalidCredentialsShowsError(String loginId, String password) {
        loginPage.login(loginId, password);

        Assert.assertTrue(loginPage.hasError(), "Phải hiện thông báo lỗi với: " + loginId);
        Assert.assertTrue(loginPage.getCurrentUrl().contains("/login"), "Phải ở lại trang đăng nhập");
        Assert.assertFalse(loginPage.getErrorMessage().isBlank());
    }

    @Test(groups = "regression", description = "Đăng nhập Admin thật -> rời khỏi trang /login")
    public void adminLoginRedirectsAwayFromLogin() {
        if (!DB_AVAILABLE || ADMIN_USER.isBlank() || ADMIN_PASS.isBlank()) {
            throw new SkipException("Cần -Dui.db=true -Dadmin.user=... -Dadmin.pass=...");
        }
        loginPage.login(ADMIN_USER, ADMIN_PASS);
        loginPage.waitForUrlNotContains("/login");
        Assert.assertFalse(loginPage.getCurrentUrl().contains("/login"));
    }
}