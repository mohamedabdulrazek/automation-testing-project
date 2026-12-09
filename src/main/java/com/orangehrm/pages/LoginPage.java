package com.orangehrm.pages;

import com.orangehrm.config.ConfigReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.stream.Collectors;

/** /web/index.php/auth/login */
public class LoginPage extends BasePage {

    private static final By USERNAME = By.name("username");
    private static final By PASSWORD = By.name("password");
    private static final By LOGIN_BUTTON = By.cssSelector("button[type='submit']");
    private static final By ERROR_ALERT = By.cssSelector(".oxd-alert-content-text");
    private static final By FIELD_ERRORS = By.cssSelector(".oxd-input-field-error-message");
    private static final By LOGIN_HEADING = By.cssSelector(".orangehrm-login-title");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open the OrangeHRM login page")
    public LoginPage open() {
        driver.get(ConfigReader.get("base.url") + "auth/login");
        waitForVisible(USERNAME);
        return this;
    }

    @Step("Enter username ''{0}''")
    public LoginPage enterUsername(String username) {
        type(USERNAME, username);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        type(PASSWORD, password);
        return this;
    }

    @Step("Click Login")
    public LoginPage clickLogin() {
        click(LOGIN_BUTTON);
        return this;
    }

    @Step("Log in as ''{0}''")
    public DashboardPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new DashboardPage(driver);
    }

    @Step("Log in with an empty username and password")
    public LoginPage clickLoginWithEmptyFields() {
        click(LOGIN_BUTTON);
        return this;
    }

    public boolean isLoginPageDisplayed() {
        return isVisible(USERNAME) && isVisible(LOGIN_BUTTON);
    }

    public String getLoginHeading() {
        return readText(LOGIN_HEADING);
    }

    @Step("Read the login error message")
    public String getErrorMessage() {
        return readText(ERROR_ALERT);
    }

    @Step("Read the field validation messages")
    public List<String> getFieldValidationMessages() {
        waitForVisible(FIELD_ERRORS);
        return findAll(FIELD_ERRORS).stream()
                .map(element -> element.getText().trim())
                .filter(text -> !text.isEmpty())
                .collect(Collectors.toList());
    }
}
