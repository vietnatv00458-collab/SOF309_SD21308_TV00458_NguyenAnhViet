package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private final By txtHoTen = By.id("hoTen");
    private final By txtSdt = By.id("sdt");
    private final By txtMatKhau = By.id("matKhau");
    private final By txtXacNhan = By.id("xacNhanMatKhau");
    private final By txtEmail = By.id("email");
    private final By txtDiaChi = By.id("diaChi");
    private final By btnRegister = By.cssSelector("form.login-form button[type='submit']");
    private final By lnkBack = By.cssSelector("a.btn-login");
    private final By lblHeading = By.cssSelector(".login-box h2");
    private final By lblError = By.cssSelector(".error-message");

    private final String baseUrl;

    public RegisterPage(WebDriver driver, String baseUrl) {
        super(driver);
        this.baseUrl = baseUrl;
    }

    public RegisterPage open() {
        open(baseUrl + "/register");
        waitVisible(txtHoTen);
        return this;
    }

    public boolean isLoaded() {
        return isVisible(txtHoTen) && isVisible(txtSdt)
                && isVisible(txtMatKhau) && isVisible(txtXacNhan);
    }

    public String getHeading() {
        return textOf(lblHeading);
    }

    public RegisterPage fillForm(String hoTen, String sdt, String matKhau, String xacNhan,
                                 String email, String diaChi) {
        type(txtHoTen, hoTen);
        type(txtSdt, sdt);
        type(txtMatKhau, matKhau);
        type(txtXacNhan, xacNhan);
        type(txtEmail, email);
        type(txtDiaChi, diaChi);
        return this;
    }

    public void submit() {
        click(btnRegister);
    }

    public boolean isHoTenInvalid() {
        return isFieldInvalid(txtHoTen);
    }

    public boolean isMatKhauInvalid() {
        return isFieldInvalid(txtMatKhau);
    }

    public boolean hasError() {
        return isVisible(lblError);
    }

    public String getErrorMessage() {
        return textOf(lblError);
    }

    public LoginPage clickBackToLogin() {
        click(lnkBack);
        return new LoginPage(driver, baseUrl);
    }
}