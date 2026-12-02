package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.CrudPage;
import com.poly.sof309.ui.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CrudTest extends BaseTest {

    private static final String MA_KH = "KT" + (System.currentTimeMillis() % 100000);
    private static final String TEN_CU = "Khach Test Selenium";
    private static final String TEN_MOI = "Khach Test Da Sua";

    private CrudPage crud;

    @Override
    protected boolean requiresAdmin() {
        return true;
    }

    @BeforeClass(dependsOnMethods = "setUpBrowser")
    public void loginAsAdmin() {
        new LoginPage(driver, BASE_URL).open().login(ADMIN_USER, ADMIN_PASS);
        new LoginPage(driver, BASE_URL).waitForUrlNotContains("/login");
        crud = new CrudPage(driver, BASE_URL);
    }

    @Test(groups = "regression", description = "Thêm khách hàng mới")
    public void addCustomer() {
        crud.addCustomer(MA_KH, TEN_CU, "0911000111", "kt@test.com", "HCM");
        crud.waitForUrlContains("/khachhang");
        Assert.assertTrue(crud.hasRow(MA_KH), "Khách mới phải xuất hiện trong danh sách");
    }

    @Test(groups = "regression", dependsOnMethods = "addCustomer",
            description = "Dòng vừa thêm có đúng họ tên")
    public void addedCustomerHasCorrectName() {
        crud.openList();
        Assert.assertTrue(crud.getRowText(MA_KH).contains(TEN_CU));
    }

    @Test(groups = "regression", dependsOnMethods = "addCustomer",
            description = "Thêm trùng mã -> báo lỗi")
    public void duplicateCodeShowsError() {
        crud.addCustomer(MA_KH, "Nguoi Khac", "0911000222", "", "");
        Assert.assertTrue(crud.hasError());
        Assert.assertEquals(crud.getErrorMessage(), "Mã khách hàng đã tồn tại!");
    }

    @Test(groups = "regression", dependsOnMethods = "addedCustomerHasCorrectName",
            description = "Sửa họ tên khách hàng")
    public void editCustomer() {
        crud.openList();
        crud.clickEdit(MA_KH);
        Assert.assertTrue(crud.isMaKHReadonly(), "Mã KH phải readonly khi sửa");
        crud.fillForm(null, TEN_MOI, "0911000111", "kt@test.com", "HCM");
        crud.save();

        crud.waitForUrlContains("/khachhang");
        Assert.assertTrue(crud.getRowText(MA_KH).contains(TEN_MOI));
    }

    @Test(groups = "regression", dependsOnMethods = {"editCustomer", "duplicateCodeShowsError"},
            description = "Xóa khách hàng (dọn dữ liệu test)")
    public void deleteCustomer() {
        crud.openList();
        crud.clickDelete(MA_KH);
        Assert.assertTrue(crud.waitRowGone(MA_KH), "Khách đã xóa không còn trong danh sách");
    }
}