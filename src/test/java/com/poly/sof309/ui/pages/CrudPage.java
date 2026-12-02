package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CrudPage extends BasePage {

    private final By lblListTitle = By.cssSelector(".page-header h2");
    private final By btnAdd = By.cssSelector("a.btn-add");
    private final By lblError = By.cssSelector(".alert-error");

    private final By txtMaKH = By.id("maKH");
    private final By txtHoTen = By.id("hoTen");
    private final By txtSdt = By.id("sdt");
    private final By txtEmail = By.id("email");
    private final By txtDiaChi = By.id("diaChi");
    private final By btnSave = By.cssSelector("form button.btn-save");

    private final String baseUrl;

    public CrudPage(WebDriver driver, String baseUrl) {
        super(driver);
        this.baseUrl = baseUrl;
    }

    private By row(String maKH) {
        return By.xpath("//table[contains(@class,'data-table')]//tr[td[normalize-space()='" + maKH + "']]");
    }

    private By rowAction(String maKH, String cssClass) {
        return By.xpath("//table[contains(@class,'data-table')]//tr[td[normalize-space()='" + maKH
                + "']]//a[contains(@class,'" + cssClass + "')]");
    }

    public CrudPage openList() {
        open(baseUrl + "/khachhang");
        waitVisible(lblListTitle);
        return this;
    }

    public String getListTitle() {
        return textOf(lblListTitle);
    }

    public boolean hasRow(String maKH) {
        return isVisible(row(maKH));
    }

    public String getRowText(String maKH) {
        return textOf(row(maKH));
    }

    public boolean waitRowGone(String maKH) {
        return isNotPresent(row(maKH));
    }

    public void clickAdd() {
        click(btnAdd);
        waitVisible(txtMaKH);
    }

    public void clickEdit(String maKH) {
        click(rowAction(maKH, "btn-edit"));
        waitVisible(txtHoTen);
    }

    public void clickDelete(String maKH) {
        click(rowAction(maKH, "btn-delete"));
        acceptAlertIfPresent();
    }

    public boolean hasError() {
        return isVisible(lblError);
    }

    public String getErrorMessage() {
        return textOf(lblError);
    }

    public CrudPage fillForm(String maKH, String hoTen, String sdt, String email, String diaChi) {
        if (maKH != null) {
            type(txtMaKH, maKH);
        }
        type(txtHoTen, hoTen);
        type(txtSdt, sdt);
        type(txtEmail, email);
        type(txtDiaChi, diaChi);
        return this;
    }

    public void save() {
        click(btnSave);
    }

    public boolean isMaKHReadonly() {
        return "true".equals(waitVisible(txtMaKH).getAttribute("readonly"));
    }

    public void addCustomer(String maKH, String hoTen, String sdt, String email, String diaChi) {
        openList();
        clickAdd();
        fillForm(maKH, hoTen, sdt, email, diaChi);
        save();
    }
}