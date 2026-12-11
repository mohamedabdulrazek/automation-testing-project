package com.orangehrm.utils;

import com.orangehrm.driver.DriverFactory;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

/** Puts a screenshot and the page source in the Allure report when a test fails. */
public final class ScreenshotUtils {

    private static final Logger log = LogManager.getLogger(ScreenshotUtils.class);

    private ScreenshotUtils() {
    }

    public static void attachScreenshot(String attachmentName) {
        try {
            WebDriver driver = DriverFactory.getDriver();
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(attachmentName, "image/png", new ByteArrayInputStream(screenshot), "png");
        } catch (RuntimeException e) {
            log.error("Could not capture a screenshot: {}", e.getMessage());
        }
    }

    public static void attachPageSource(String attachmentName) {
        try {
            String pageSource = DriverFactory.getDriver().getPageSource();
            Allure.addAttachment(attachmentName, "text/html",
                    new ByteArrayInputStream(pageSource.getBytes(StandardCharsets.UTF_8)), "html");
        } catch (RuntimeException e) {
            log.error("Could not capture the page source: {}", e.getMessage());
        }
    }
}
