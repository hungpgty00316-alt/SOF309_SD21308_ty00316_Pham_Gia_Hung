package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.CrudPage;
import com.poly.sof309.ui.pages.LoginPage;
import java.util.UUID;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TestNgProductScenarios extends TestNgBrowser {
    private CrudPage products;
    private String productToDelete;

    @BeforeClass(alwaysRun = true)
    public void openShop() {
        openBrowser();
        driver.get(UiBrowser.url("/dangnhap"));
        LoginPage login = new LoginPage(driver);
        login.login(System.getProperty("ui.shop", "pob_demo_shop"),
                System.getProperty("ui.password", "PobDemo@2026"));
        login.waitForRedirect(UiBrowser.url("/shop"));
        driver.get(UiBrowser.url("/shop/products"));
        products = new CrudPage(driver);
    }

    // Ca kiểm tra trang danh sách sản phẩm mở được.
    @Test(groups = {"smoke", "regression"})
    public void opensProductList() {
        assertTrue(products.isProductListAvailable());
    }

    // Ca chạy sau khi mở được danh sách, kiểm tra sản phẩm mới xuất hiện và có thông báo thành công.
    @Test(groups = "regression", dependsOnMethods = "opensProductList")
    public void createsProduct() {
        String name = "TestNG " + UUID.randomUUID();
        products.createProduct(name, System.getProperty("ui.category", "Bánh ngọt"), "M", "45000");
        assertTrue(products.waitForProduct(name));
        productToDelete = name;
        assertTrue(products.getSuccessMessage().contains("Thêm sản phẩm thành công"));
    }

    // Xóa đúng sản phẩm vừa tạo. Nếu bước tạo lỗi, TestNG bỏ qua bước này.
    @Test(groups = "regression", dependsOnMethods = "createsProduct")
    public void deletesCreatedProduct() {
        products.deleteProduct(productToDelete);
        assertTrue(products.getSuccessMessage().contains("Xóa sản phẩm thành công"));
        productToDelete = null;
    }

    @AfterClass(alwaysRun = true)
    public void removeRemainingFixture() {
        if (productToDelete != null) {
            driver.get(UiBrowser.url("/shop/products"));
            products.deleteProduct(productToDelete);
        }
    }
}