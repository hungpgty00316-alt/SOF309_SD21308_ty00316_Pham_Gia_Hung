package com.poly.sof309.ui.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

// Cấu hình trình duyệt dùng chung cho JUnit và TestNG.
final class UiBrowser {
    private UiBrowser() {
    }

    static WebDriver open() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000");
        String binary = System.getProperty("ui.chromeBinary", "");
        if (!binary.isBlank()) {
            options.setBinary(binary);
        }
        if (Boolean.getBoolean("ui.headless")) {
            options.addArguments("--headless=new");
        }
        return new ChromeDriver(options);
    }

    static String url(String path) {
        String baseUrl = System.getProperty("ui.baseUrl", "http://localhost:8080");
        return baseUrl.replaceFirst("/+$", "") + path;
    }
}
