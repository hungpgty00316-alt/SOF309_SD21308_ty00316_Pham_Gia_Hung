package com.poly.sof309.ui.tests;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ScreenshotOnFailure implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        if (!(result.getInstance() instanceof TestNgBrowser test)
                || !(test.driver instanceof TakesScreenshot camera)) {
            return;
        }

        // Không đưa dữ liệu đăng nhập hoặc tham số test vào tên ảnh.
        Path directory = Path.of("screenshots");
        String prefix = result.getTestClass().getRealClass().getSimpleName()
                + "-" + result.getMethod().getMethodName() + "-";
        try {
            byte[] png = camera.getScreenshotAs(OutputType.BYTES);
            Files.createDirectories(directory);
            Path output = Files.createTempFile(directory, prefix, ".png");
            Files.write(output, png);
            Reporter.log("Ảnh lỗi: " + output, true);
        } catch (IOException | WebDriverException error) {
            // Giữ nguyên lỗi gốc của ca kiểm thử nếu không chụp được ảnh.
            Reporter.log("Không thể lưu ảnh lỗi: " + error.getMessage(), true);
        }
    }
}