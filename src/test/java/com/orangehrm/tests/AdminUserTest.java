package com.orangehrm.tests;

import com.orangehrm.driver.DriverFactory;
import com.orangehrm.pages.AdminUsersPage;
import com.orangehrm.utils.RetryAnalyzer;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

@Epic("OrangeHRM QA Assignment")
@Feature("Admin - User Management")
public class AdminUserTest extends BaseTest {

    @Test(description = "TC9: Verify the Admin > Add User form fields",
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Add user form")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAddUserFormFields() {
        loginAsValidUser();

        AdminUsersPage usersPage = new AdminUsersPage(DriverFactory.getDriver())
                .open()
                .clickAdd();

        List<String> labels = usersPage.getFormLabels();
        Assert.assertTrue(labels.contains("User Role"),
                "The Add User form should have a User Role field, labels were: " + labels);
        Assert.assertTrue(labels.contains("Employee Name"),
                "The Add User form should have an Employee Name field, labels were: " + labels);
        Assert.assertTrue(labels.contains("Username"),
                "The Add User form should have a Username field, labels were: " + labels);
        Assert.assertTrue(labels.contains("Password"),
                "The Add User form should have a Password field, labels were: " + labels);
    }
}
