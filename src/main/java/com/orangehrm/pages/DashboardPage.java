package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** /web/index.php/dashboard/index */
public class DashboardPage extends BasePage {

    private static final By BREADCRUMB_MODULE = By.cssSelector(".oxd-topbar-header-breadcrumb h6");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    @Step("Wait for the Dashboard page to load")
    public DashboardPage waitForDashboard() {
        waitForUrlContains("/dashboard/index");
        waitForVisible(BREADCRUMB_MODULE);
        return this;
    }

    public boolean isDashboardDisplayed() {
        return getCurrentUrl().contains("/dashboard/index") && isVisible(BREADCRUMB_MODULE);
    }

    public String getHeaderText() {
        return readText(BREADCRUMB_MODULE);
    }
}
