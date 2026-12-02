package com.poly.sof309.ui.listeners;

import com.poly.sof309.ui.tests.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotListener implements ITestListener {

    private static final Path DIR = Paths.get("screenshots");
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    @Override
    public void onTestFailure(ITestResult result) {
        Object instance = result.getInstance();
        if (!(instance instanceof BaseTest)) {
            return;
        }
        WebDriver driver = ((BaseTest) instance).getDriver();
        if (!(driver instanceof TakesScreenshot)) {
            return;
        }
        try {
            Files.createDirectories(DIR);
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String name = result.getTestClass().getRealClass().getSimpleName()
                    + "_" + result.getMethod().getMethodName()
                    + "_" + LocalDateTime.now().format(FMT) + ".png";
            Path target = DIR.resolve(name);
            Files.copy(src.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("[ScreenshotListener] Đã lưu ảnh lỗi: " + target.toAbsolutePath());
        } catch (Exception e) {
            System.out.println("[ScreenshotListener] Không chụp được ảnh: " + e.getMessage());
        }
    }
}