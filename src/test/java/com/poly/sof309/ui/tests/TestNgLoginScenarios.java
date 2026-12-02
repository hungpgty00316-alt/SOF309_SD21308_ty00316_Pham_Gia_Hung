package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.LoginPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TestNgLoginScenarios extends TestNgBrowser {
    private enum Account {
        CUSTOMER, SHOP
    }

    @BeforeMethod(alwaysRun = true)
    public void startLogin() {
        openBrowser();
        driver.get(UiBrowser.url("/dangnhap"));
    }

    // Mỗi dòng dữ liệu chạy một ca đăng nhập cho loại tài khoản và đường dẫn đích tương ứng.
    @DataProvider(name = "loginAccounts")
    public Object[][] loginAccounts() {
        // TestNG ghi tham số vào báo cáo, nên chỉ truyền loại tài khoản và URL mong đợi.
        return new Object[][]{
                {Account.CUSTOMER, "/user/home"},
                {Account.SHOP, "/shop"}
        };
    }

    @Test(groups = {"smoke", "regression"}, dataProvider = "loginAccounts")
    public void logsInWithValidAccount(Account account, String expectedPath) {
        String username = switch (account) {
            case CUSTOMER -> System.getProperty("ui.customer", "pob_demo_user");
            case SHOP -> System.getProperty("ui.shop", "pob_demo_shop");
        };
        LoginPage login = new LoginPage(driver);
        login.login(username, System.getProperty("ui.password", "PobDemo@2026"));
        assertTrue(login.waitForRedirect(UiBrowser.url(expectedPath)));
    }

    // Ca TestNG gửi mật khẩu sai và đọc thông báo lỗi trên trang đăng nhập.
    @Test(groups = "regression")
    public void rejectsIncorrectPassword() {
        LoginPage login = new LoginPage(driver);
        login.login(System.getProperty("ui.customer", "pob_demo_user"), "WrongPass@2026");
        assertTrue(login.getErrorMessage().contains("Tên đăng nhập hoặc mật khẩu không đúng"));
    }
}