package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By txtLoginId = By.id("loginId");
    private final By txtPassword = By.id("password");
    private final By btnLogin = By.cssSelector("form.login-form button[type='submit']");
    private final By lnkRegister = By.cssSelector("a.btn-register");
    private final By lnkForgot = By.cssSelector(".auth-links a");
    private final By lblHeading = By.cssSelector(".login-box h2");
    private final By lblError = By.cssSelector(".error-message");

    private final String baseUrl;

    public LoginPage(WebDriver driver, String baseUrl) {
        super(driver);
        this.baseUrl = baseUrl;
    }

    public LoginPage open() {
        open(baseUrl + "/login");
        waitVisible(txtLoginId);
        return this;
    }

    public boolean isLoaded() {
        return isVisible(txtLoginId) && isVisible(txtPassword) && isVisible(btnLogin);
    }

    public String getHeading() {
        return textOf(lblHeading);
    }

    public LoginPage enterLoginId(String loginId) {
        type(txtLoginId, loginId);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(txtPassword, password);
        return this;
    }

    public void clickLogin() {
        click(btnLogin);
    }

    public void login(String loginId, String password) {
        enterLoginId(loginId);
        enterPassword(password);
        clickLogin();
    }

    public boolean hasError() {
        return isVisible(lblError);
    }

    public String getErrorMessage() {
        return textOf(lblError);
    }

    public boolean isForgotPasswordLinkVisible() {
        return isVisible(lnkForgot);
    }

    public RegisterPage clickRegisterLink() {
        click(lnkRegister);
        return new RegisterPage(driver, baseUrl);
    }
}