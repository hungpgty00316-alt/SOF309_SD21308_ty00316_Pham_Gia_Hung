package com.poly.sof309.ui.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

// Dùng chung cấu hình Chrome và địa chỉ web cho các bài Selenium.
abstract class ChromeUiTest {
    protected WebDriver driver;

    // Mỗi ca có một phiên Chrome riêng. Tùy chọn ui.headless cho phép chạy ẩn.
    @BeforeEach
    void openChrome() {
        driver = UiBrowser.open();
    }

    // Đóng phiên Chrome kể cả khi ca kiểm thử thất bại.
    @AfterEach
    void closeChrome() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected String url(String path) {
        return UiBrowser.url(path);
    }
}
