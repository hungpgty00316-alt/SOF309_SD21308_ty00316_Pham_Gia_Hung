package com.poly.sof309.ui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Định vị và thao tác trên trang đăng nhập theo Page Object Model.
public class LoginPage {
    private static final By USERNAME = By.name("username");
    private static final By PASSWORD = By.id("password");
    private static final By SUBMIT = By.cssSelector("form[action$='/dangnhap'] button[type='submit']");
    private static final By ERROR = By.cssSelector(".alert-error");

    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        // Chờ tối đa 10 giây cho điều kiện, chẳng hạn ô nhập có thể tương tác.
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUsername(String username) {
        var field = wait.until(ExpectedConditions.elementToBeClickable(USERNAME));
        field.clear();
        field.sendKeys(username);
    }

    public void enterPassword(String password) {
        var field = wait.until(ExpectedConditions.elementToBeClickable(PASSWORD));
        field.clear();
        field.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(SUBMIT)).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ERROR)).getText();
    }

    public boolean waitForRedirect(String url) {
        return wait.until(ExpectedConditions.urlToBe(url));
    }
}