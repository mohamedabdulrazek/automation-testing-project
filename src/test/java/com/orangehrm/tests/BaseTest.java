package com.orangehrm.tests;

import com.orangehrm.driver.DriverFactory;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.JsonDataReader;
import com.orangehrm.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;
import java.util.Map;


public abstract class BaseTest {

    protected static final Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        DriverFactory.initDriver();
        log.info("START '{}' on thread '{}'", method.getName(), Thread.currentThread().getName());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            log.error("FAILED '{}' - {}", result.getName(), result.getThrowable());
            ScreenshotUtils.attachScreenshot("Failure screenshot - " + result.getName());
            ScreenshotUtils.attachPageSource("Page source at failure - " + result.getName());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            log.info("PASSED '{}'", result.getName());
        }
        DriverFactory.quitDriver();
    }


    protected DashboardPage loginAsValidUser() {
        Map<String, String> credentials = JsonDataReader.getFirstRow("validLogin");
        log.info("Logging in as '{}'", credentials.get("username"));
        return new LoginPage(DriverFactory.getDriver())
                .open()
                .login(credentials.get("username"), credentials.get("password"))
                .waitForDashboard();
    }
}
