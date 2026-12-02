package com.poly.sof309.ui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Điền và gửi form đăng ký. Bài test gọi lớp này để đọc lỗi xác nhận mật khẩu.
public class RegisterPage {
    private final WebDriverWait wait;

    public RegisterPage(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void register(String fullName, String phone, String username, String email,
                         String password, String confirmation) {
        type(By.name("fullname"), fullName);
        type(By.name("phone"), phone);
        type(By.id("username"), username);
        type(By.name("email"), email);
        type(By.id("password"), password);
        type(By.id("confirm_password"), confirmation);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("form[action$='/dangky'] button[type='submit']"))).click();
    }

    public String getPasswordError() {
        By error = By.id("passwordError");
        wait.until(driver -> !driver.findElement(error).getText().isBlank());
        return wait.until(ExpectedConditions.visibilityOfElementLocated(error)).getText();
    }

    private void type(By locator, String value) {
        var field = wait.until(ExpectedConditions.elementToBeClickable(locator));
        field.clear();
        field.sendKeys(value);
    }
}