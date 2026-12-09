package com.orangehrm.driver;

import com.orangehrm.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/** Gives every thread its own browser, so the parallel run does not mix sessions. */
public final class DriverFactory {

    private static final Logger log = LogManager.getLogger(DriverFactory.class);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("No WebDriver for thread " + Thread.currentThread().getName()
                    + ". Call DriverFactory.initDriver() first.");
        }
        return driver;
    }

    public static void initDriver() {
        if (DRIVER.get() == null) {
            DRIVER.set(createDriver());
        }
    }

    private static WebDriver createDriver() {
        String browser = ConfigReader.get("browser");
        if (!"chrome".equalsIgnoreCase(browser)) {
            throw new IllegalArgumentException("Unsupported browser in config.properties: " + browser);
        }

        ChromeOptions options = new ChromeOptions();
        if (ConfigReader.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        options.addArguments(
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-gpu",
                "--window-size=1920,1080",
                "--remote-allow-origins=*");
        options.addArguments("--disable-features=Translate,AcceptCHFrame");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getInt("page.load.timeout")));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().window().setSize(new Dimension(1920, 1080));

        log.info("Chrome started for thread {}", Thread.currentThread().getName());
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } catch (RuntimeException e) {
                log.warn("Browser for thread {} did not shut down cleanly: {}",
                        Thread.currentThread().getName(), e.getMessage());
            } finally {
                DRIVER.remove();
            }
        }
    }
}
