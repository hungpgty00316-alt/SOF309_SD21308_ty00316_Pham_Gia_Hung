package com.poly.sof309.ui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

// Đóng gói thao tác thêm, sửa tên và xóa mềm sản phẩm trên giao diện Shop.
public class CrudPage {
    private static final By ADD = By.cssSelector("button[onclick='openProductModal()']");
    private static final By PRODUCT_NAMES = By.cssSelector(".product-name");
    private static final By SAVE = By.cssSelector("button[form='productForm'][type='submit']");
    private final WebDriverWait wait;

    public CrudPage(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void createProduct(String name, String category, String size, String price) {
        click(ADD);
        type(By.id("productName"), name);
        new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("productTypeId"))))
                .selectByVisibleText(category);
        type(By.name("sizeName[]"), size);
        type(By.name("sizePrice[]"), price);
        click(SAVE);
    }

    public boolean isProductListAvailable() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ADD)).isDisplayed();
    }

    public void renameProduct(String name, String newName) {
        productCard(name).findElement(By.cssSelector("a[href*='action=edit']")).click();
        type(By.id("productName"), newName);
        click(SAVE);
    }

    public void deleteProduct(String name) {
        productCard(name).findElement(By.cssSelector("form button[type='submit']")).click();
        click(By.cssSelector(".pob-dialog-overlay .pob-btn-ok, .pob-dialog-overlay .pob-btn-danger"));
    }

    public boolean waitForProduct(String name) {
        return wait.until(driver -> driver.findElements(PRODUCT_NAMES).stream()
                .anyMatch(element -> element.getText().equals(name)));
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-success")))
                .getText();
    }

    // Tìm đúng thẻ theo tên đầy đủ để thao tác trên sản phẩm của ca kiểm thử.
    private WebElement productCard(String name) {
        waitForProduct(name);
        return wait.until(driver -> driver.findElements(PRODUCT_NAMES).stream()
                .filter(element -> element.getText().equals(name))
                .findFirst()
                .map(element -> element.findElement(By.xpath("./ancestor::*[@data-name][1]")))
                .orElse(null));
    }

    private void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    private void type(By locator, String value) {
        var field = wait.until(ExpectedConditions.elementToBeClickable(locator));
        field.clear();
        field.sendKeys(value);
    }
}
