package com.orangehrm.pages;

import com.orangehrm.components.SidebarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** PIM > Add Employee (/web/index.php/pim/addEmployee) */
public class AddEmployeePage extends BasePage {

    private static final By FIRST_NAME = By.name("firstName");
    private static final By LAST_NAME = By.name("lastName");
    private static final By SAVE_BUTTON = By.cssSelector("button[type='submit']");
    private static final By FIELD_ERRORS = By.cssSelector(".oxd-input-field-error-message");

    public AddEmployeePage(WebDriver driver) {
        super(driver);
    }

    @Step("Open PIM > Add Employee")
    public AddEmployeePage open() {
        new SidebarComponent(driver).clickMenu("PIM");
        click(By.xpath("//*[contains(@class,'oxd-topbar-body-nav-tab-item') and normalize-space()='Add Employee']"));
        waitForUrlContains("/pim/addEmployee");
        waitForVisible(FIRST_NAME);
        return this;
    }

    @Step("Enter the first name ''{0}''")
    public AddEmployeePage enterFirstName(String firstName) {
        type(FIRST_NAME, firstName);
        return this;
    }

    @Step("Enter the last name ''{0}''")
    public AddEmployeePage enterLastName(String lastName) {
        type(LAST_NAME, lastName);
        return this;
    }

    @Step("Click Save")
    public void clickSave() {
        click(SAVE_BUTTON);
    }

    public boolean isFirstNameDisplayed() {
        return isVisible(FIRST_NAME);
    }

    public boolean isLastNameDisplayed() {
        return isVisible(LAST_NAME);
    }

    public boolean isAddEmployeePageDisplayed() {
        return getCurrentUrl().contains("/pim/addEmployee") && isVisible(FIRST_NAME) && isVisible(LAST_NAME);
    }

    @Step("Read the first name validation message")
    public String getFirstNameValidationMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(FIELD_ERRORS));
        return findAll(FIELD_ERRORS).get(0).getText().trim();
    }

    @Step("Wait for the new employee's Personal Details page")
    public boolean isPersonalDetailsPageDisplayed() {
        try {
            waitForUrlContains("/pim/viewPersonalDetails");
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }
}
