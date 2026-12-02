package com.poly.sof309.ui.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;

abstract class TestNgBrowser {
    protected WebDriver driver;

    protected void openBrowser() {
        closeBrowser();
        driver = UiBrowser.open();
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}