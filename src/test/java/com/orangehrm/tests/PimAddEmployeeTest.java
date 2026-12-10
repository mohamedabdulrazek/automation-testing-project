package com.orangehrm.tests;

import com.orangehrm.driver.DriverFactory;
import com.orangehrm.pages.AddEmployeePage;
import com.orangehrm.pages.PimEmployeeListPage;
import com.orangehrm.utils.RetryAnalyzer;
import com.orangehrm.utils.TestDataProvider;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

@Epic("OrangeHRM QA Assignment")
@Feature("PIM - Add Employee")
public class PimAddEmployeeTest extends BaseTest {

    @Test(description = "TC6: Open the Add Employee page from the PIM menu",
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Add employee form")
    @Severity(SeverityLevel.NORMAL)
    public void openAddEmployeePage() {
        loginAsValidUser();

        AddEmployeePage addEmployeePage = new AddEmployeePage(DriverFactory.getDriver()).open();

        Assert.assertTrue(addEmployeePage.getCurrentUrl().contains("/pim/addEmployee"),
                "The URL should contain /pim/addEmployee but was " + addEmployeePage.getCurrentUrl());
        Assert.assertTrue(addEmployeePage.isFirstNameDisplayed(), "The First Name field should be displayed");
        Assert.assertTrue(addEmployeePage.isLastNameDisplayed(), "The Last Name field should be displayed");
    }

    @Test(description = "TC7: Add a new employee with an empty required First Name",
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Add employee validation")
    @Severity(SeverityLevel.NORMAL)
    public void addEmployeeWithEmptyFirstName() {
        loginAsValidUser();

        AddEmployeePage addEmployeePage = new AddEmployeePage(DriverFactory.getDriver())
                .open()
                .enterLastName("OnlyLastName");

        addEmployeePage.clickSave();

        Assert.assertEquals(addEmployeePage.getFirstNameValidationMessage(), "Required",
                "The First Name field should show the required-field validation message");
        Assert.assertTrue(addEmployeePage.getCurrentUrl().contains("/pim/addEmployee"),
                "The form should not be submitted while First Name is empty");
    }

    @Test(description = "TC8: End-to-end - add a new employee and find it in the employee list",
            dataProvider = "newEmployeeData", dataProviderClass = TestDataProvider.class,
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Add employee end to end")
    @Severity(SeverityLevel.BLOCKER)
    public void addNewEmployeeEndToEnd(Map<String, String> data) {
        // unique last name, because other people use the same demo database
        String uniqueSuffix = String.valueOf(System.currentTimeMillis()).substring(7);
        String firstName = data.get("firstName");
        String lastName = data.get("lastName") + uniqueSuffix;
        log.info("Creating employee '{} {}'", firstName, lastName);

        loginAsValidUser();

        AddEmployeePage addEmployeePage = new AddEmployeePage(DriverFactory.getDriver())
                .open()
                .enterFirstName(firstName)
                .enterLastName(lastName);
        addEmployeePage.clickSave();

        Assert.assertTrue(addEmployeePage.isPersonalDetailsPageDisplayed(),
                "The Personal Details page should open for the new employee but the URL was "
                        + addEmployeePage.getCurrentUrl());

        PimEmployeeListPage employeeListPage = new PimEmployeeListPage(DriverFactory.getDriver())
                .open()
                .searchFor(lastName);

        Assert.assertTrue(employeeListPage.isEmployeeInResults(lastName),
                "The newly created employee '" + firstName + " " + lastName
                        + "' should appear in the employee list but the table showed: "
                        + employeeListPage.getResultRowTexts());
    }
}
