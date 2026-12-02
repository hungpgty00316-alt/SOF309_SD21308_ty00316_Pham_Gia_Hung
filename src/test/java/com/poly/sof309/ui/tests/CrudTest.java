package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.CrudPage;
import com.poly.sof309.ui.pages.LoginPage;
import java.util.UUID;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import static org.junit.jupiter.api.Assertions.assertTrue;

// Ca này thuộc cả Smoke và Regression, chạy khi bật ui.enabled.
@EnabledIfSystemProperty(named = "ui.enabled", matches = "true")
@Tag("regression")
class CrudTest extends ChromeUiTest {
    @Tag("smoke")
    // Ca Selenium đăng nhập bằng tài khoản cửa hàng, tạo rồi xóa sản phẩm kiểm thử.
    @Test
    void createsAndRemovesProduct() {
        driver.get(url("/dangnhap"));
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(System.getProperty("ui.shop", "pob_demo_shop"),
                System.getProperty("ui.password", "PobDemo@2026"));
        assertTrue(loginPage.waitForRedirect(url("/shop")));

        driver.get(url("/shop/products"));
        CrudPage products = new CrudPage(driver);
        // Tạo tên riêng cho mỗi lần chạy để tìm đúng sản phẩm thử nghiệm.
        String name = "Selenium " + UUID.randomUUID();
        products.createProduct(name, System.getProperty("ui.category", "Bánh ngọt"), "M", "45000");
        assertTrue(products.waitForProduct(name));
        try {
            assertTrue(products.getSuccessMessage().contains("Thêm sản phẩm thành công"));
        // Chuyển sản phẩm vào thùng rác kể cả khi kiểm tra thông báo thêm thành công thất bại.
        } finally {
            products.deleteProduct(name);
        }
        assertTrue(products.getSuccessMessage().contains("Xóa sản phẩm thành công"));
    }
}