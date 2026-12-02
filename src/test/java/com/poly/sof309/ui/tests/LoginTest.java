package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.LoginPage;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import static org.junit.jupiter.api.Assertions.assertTrue;

// Chỉ mở Chrome khi bật ui.enabled. Cả lớp thuộc Regression, còn @Tag("smoke") chọn riêng ca đăng nhập thành công.
@EnabledIfSystemProperty(named = "ui.enabled", matches = "true")
@Tag("regression")
public class LoginTest extends ChromeUiTest {
    @Tag("smoke")
    @Test
    void logsInAsCustomer() {
        driver.get(url("/dangnhap"));
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(System.getProperty("ui.customer", "pob_demo_user"),
                System.getProperty("ui.password", "PobDemo@2026"));

        // Kiểm tra khách hàng được chuyển đến đúng trang sau khi đăng nhập.
        assertTrue(loginPage.waitForRedirect(url("/user/home")));
    }

    @Test
    void rejectsIncorrectPassword() {
        driver.get(url("/dangnhap"));
        LoginPage loginPage = new LoginPage(driver);
        // Dùng mật khẩu sai nhưng đúng độ dài để form gửi yêu cầu đến máy chủ.
        loginPage.login(System.getProperty("ui.customer", "pob_demo_user"), "WrongPass@2026");

        assertTrue(loginPage.getErrorMessage().contains("Tên đăng nhập hoặc mật khẩu không đúng"));
    }
}