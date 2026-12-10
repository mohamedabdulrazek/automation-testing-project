package com.orangehrm.pages;

import com.orangehrm.components.SidebarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

/** Admin > User Management > Users (/web/index.php/admin/viewSystemUsers) */
public class AdminUsersPage extends BasePage {

    private static final By USER_MANAGEMENT_TAB = By.xpath(
            "//*[contains(@class,'oxd-topbar-body-nav-tab-item') and normalize-space()='User Management']");
    private static final By USERS_ITEM = By.xpath("//a[normalize-space()='Users']");
    private static final By ADD_BUTTON = By.xpath(
            "//button[contains(@class,'oxd-button') and normalize-space()='Add']");
    private static final By FORM_LABELS = By.cssSelector(".oxd-label");
    private static final By ADD_USER_HEADING = By.cssSelector(".orangehrm-card-container h6");

    public AdminUsersPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Admin > User Management > Users")
    public AdminUsersPage open() {
        new SidebarComponent(driver).clickMenu("Admin");
        waitForUrlContains("/admin/viewSystemUsers");
        click(USER_MANAGEMENT_TAB);
        click(USERS_ITEM);
        waitForUrlContains("/admin/viewSystemUsers");
        waitForVisible(ADD_BUTTON);
        return this;
    }

    @Step("Open the Add User form")
    public AdminUsersPage clickAdd() {
        click(ADD_BUTTON);
        waitForUrlContains("/admin/saveSystemUser");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADD_USER_HEADING));
        return this;
    }

    public boolean isUsersPageDisplayed() {
        return getCurrentUrl().contains("/admin/viewSystemUsers");
    }

    @Step("Read the field labels on the Add User form")
    public List<String> getFormLabels() {
        wait.until(ExpectedConditions.presenceOfElementLocated(FORM_LABELS));
        return findAll(FORM_LABELS).stream()
                .map(label -> label.getText().trim())
                .filter(text -> !text.isEmpty())
                .collect(Collectors.toList());
    }
}
