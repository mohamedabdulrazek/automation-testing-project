package com.orangehrm.tests;

import com.orangehrm.driver.DriverFactory;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.RetryAnalyzer;
import com.orangehrm.utils.TestDataProvider;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

@Epic("OrangeHRM QA Assignment")
@Feature("Authentication")
public class LoginTest extends BaseTest {

    @Test(description = "TC1: Login with valid credentials",
            dataProvider = "validLoginData", dataProviderClass = TestDataProvider.class,
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Valid login")
    @Severity(SeverityLevel.BLOCKER)
    public void loginWithValidCredentials(Map<String, String> data) {
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver()).open();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "The login page should be displayed");

        loginPage.enterUsername(data.get("username"))
                .enterPassword(data.get("password"))
                .clickLogin();
        DashboardPage dashboardPage = new DashboardPage(DriverFactory.getDriver()).waitForDashboard();

        Assert.assertTrue(dashboardPage.getCurrentUrl().contains(data.get("expectedUrlFragment")),
                "URL should contain " + data.get("expectedUrlFragment")
                        + " but was " + dashboardPage.getCurrentUrl());
        Assert.assertEquals(dashboardPage.getHeaderText(), data.get("expectedHeader"),
                "The dashboard header should be displayed");
    }

    @Test(description = "TC2: Login with invalid credentials",
            dataProvider = "invalidLoginData", dataProviderClass = TestDataProvider.class,
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Invalid login")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithInvalidCredentials(Map<String, String> data) {
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver()).open()
                .enterUsername(data.get("username"))
                .enterPassword(data.get("password"))
                .clickLogin();

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertEquals(errorMessage, data.get("expectedError"),
                "The invalid-credentials error should be shown");
        Assert.assertTrue(loginPage.getCurrentUrl().contains("/auth/login"),
                "The user should stay on the login page after a failed login");
    }

    @Test(description = "TC3: Login with empty username and password",
            dataProvider = "emptyLoginData", dataProviderClass = TestDataProvider.class,
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Empty field validation")
    @Severity(SeverityLevel.NORMAL)
    public void loginWithEmptyFields(Map<String, String> data) {
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver()).open()
                .clickLoginWithEmptyFields();

        List<String> validationMessages = loginPage.getFieldValidationMessages();
        Assert.assertEquals(validationMessages.size(), 2,
                "A validation message is expected under both the username and the password field");
        validationMessages.forEach(message ->
                Assert.assertEquals(message, data.get("expectedError"),
                        "Each empty field should show the required-field validation message"));
        Assert.assertTrue(loginPage.getCurrentUrl().contains("/auth/login"),
                "The user should stay on the login page when both fields are empty");
    }
}
