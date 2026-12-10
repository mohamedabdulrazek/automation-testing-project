package com.orangehrm.pages;

import com.orangehrm.components.SidebarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

/** PIM > Employee List (/web/index.php/pim/viewEmployeeList) */
public class PimEmployeeListPage extends BasePage {

    private static final By EMPLOYEE_NAME_INPUT = By.cssSelector("input[placeholder='Type for hints...']");
    private static final By SEARCH_BUTTON = By.cssSelector("button[type='submit']");
    private static final By RESULT_ROWS = By.cssSelector(".oxd-table-card");
    private static final By NO_RECORDS = By.xpath(
            "//*[contains(@class,'oxd-text') and normalize-space()='No Records Found']");
    private static final By TABLE_BODY = By.cssSelector(".oxd-table-body");

    public PimEmployeeListPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open PIM > Employee List")
    public PimEmployeeListPage open() {
        new SidebarComponent(driver).clickMenu("PIM");
        waitForUrlContains("/pim/viewEmployeeList");
        waitForVisible(EMPLOYEE_NAME_INPUT);
        return this;
    }

    @Step("Search the employee list for ''{0}''")
    public PimEmployeeListPage searchFor(String employeeName) {
        type(EMPLOYEE_NAME_INPUT, employeeName);
        click(SEARCH_BUTTON);
        waitForLoadingSpinnerToDisappear();
        return this;
    }

    @Step("Wait for ''{0}'' to appear in the results table")
    public boolean isEmployeeInResults(String employeeName) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(TABLE_BODY));
            wait.until(driver -> getResultRowTexts().stream()
                    .anyMatch(rowText -> rowText.toLowerCase().contains(employeeName.toLowerCase())));
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    @Step("Wait for the 'No Records Found' message")
    public boolean isNoRecordsFoundDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(NO_RECORDS));
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public List<String> getResultRowTexts() {
        List<WebElement> rows = findAll(RESULT_ROWS);
        return rows.stream()
                .map(row -> row.getText().replaceAll("\\s+", " ").trim())
                .filter(text -> !text.isEmpty())
                .collect(Collectors.toList());
    }
}
