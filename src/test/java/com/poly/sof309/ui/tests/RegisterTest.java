package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.LoginPage;
import com.poly.sof309.ui.pages.RegisterPage;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

    private RegisterPage registerPage;

    @BeforeMethod(alwaysRun = true)
    public void openRegisterPage() {
        if (driver == null) {
            throw new SkipException("Chưa có trình duyệt (web chưa chạy ở " + BASE_URL + ")");
        }
        registerPage = new RegisterPage(driver, BASE_URL).open();
    }

    @Test(groups = "smoke", description = "Trang đăng ký hiển thị đủ các ô")
    public void registerPageLoads() {
        Assert.assertTrue(registerPage.isLoaded());
        Assert.assertTrue(registerPage.getTitle().contains("Đăng ký"));
        Assert.assertTrue(registerPage.getHeading().toUpperCase().contains("ĐĂNG KÝ"));
    }

    @Test(groups = "smoke", dependsOnMethods = "registerPageLoads",
            description = "Nút 'Quay lại' đưa về trang đăng nhập")
    public void backLinkReturnsToLogin() {
        LoginPage loginPage = registerPage.clickBackToLogin();
        loginPage.waitForUrlContains("/login");
        Assert.assertTrue(loginPage.isLoaded());
    }

    @Test(groups = "regression", description = "Bỏ trống họ tên -> trình duyệt chặn, không gửi form")
    public void emptyFullNameIsBlockedByBrowser() {
        registerPage.fillForm("", "0922222222", "abc123", "abc123", "", "");
        registerPage.submit();

        Assert.assertTrue(registerPage.isHoTenInvalid(), "Ô họ tên phải bị đánh dấu không hợp lệ");
        Assert.assertTrue(registerPage.getCurrentUrl().contains("/register"));
    }

    @DataProvider(name = "shortPasswords")
    public Object[][] shortPasswords() {
        return new Object[][]{{"a"}, {"abc12"}};
    }

    @Test(groups = "regression", dataProvider = "shortPasswords",
            description = "Mật khẩu dưới 6 ký tự -> trình duyệt chặn")
    public void shortPasswordIsBlockedByBrowser(String pwd) {
        registerPage.fillForm("Nguyễn Văn An", "0922222222", pwd, pwd, "", "");
        registerPage.submit();

        Assert.assertTrue(registerPage.isMatKhauInvalid(), "Mật khẩu '" + pwd + "' phải bị chặn");
        Assert.assertTrue(registerPage.getCurrentUrl().contains("/register"));
    }

    @Test(groups = "regression", description = "Mật khẩu xác nhận không khớp -> server báo lỗi (cần DB)")
    public void passwordMismatchShowsServerError() {
        if (!DB_AVAILABLE) {
            throw new SkipException("Cần SQL Server: chạy với -Dui.db=true");
        }
        registerPage.fillForm("Nguyễn Văn An", "0922222222", "abc123", "abc124", "", "");
        registerPage.submit();

        Assert.assertTrue(registerPage.hasError());
        Assert.assertEquals(registerPage.getErrorMessage(), "Xác nhận mật khẩu không khớp!");
    }
}