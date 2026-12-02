package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.RegisterPage;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import static org.junit.jupiter.api.Assertions.assertTrue;

// Ca này thuộc cả Smoke và Regression, chạy khi bật ui.enabled.
@EnabledIfSystemProperty(named = "ui.enabled", matches = "true")
@Tag("regression")
class RegisterTest extends ChromeUiTest {
    @Tag("smoke")
    // Ca Selenium gửi hai mật khẩu khác nhau và kiểm tra lỗi xác nhận trên form đăng ký.
    @Test
    void rejectsMismatchedPasswordConfirmation() {
        driver.get(url("/dangky"));
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register("QA Selenium", "0901234567", "qa_selenium", "selenium@example.test",
                "Selenium@2026", "Different@2026");

        // Kiểm tra form hiển thị lỗi ngay khi hai mật khẩu khác nhau.
        assertTrue(registerPage.getPasswordError().contains("không khớp"));
    }
}