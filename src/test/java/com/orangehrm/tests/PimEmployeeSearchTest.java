package com.orangehrm.tests;

import com.orangehrm.driver.DriverFactory;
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

import java.util.List;
import java.util.Map;

@Epic("OrangeHRM QA Assignment")
@Feature("PIM - Employee List")
public class PimEmployeeSearchTest extends BaseTest {

    @Test(description = "TC4: Search for an existing employee in PIM",
            dataProvider = "existingEmployeeData", dataProviderClass = TestDataProvider.class,
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Employee search")
    @Severity(SeverityLevel.CRITICAL)
    public void searchForExistingEmployee(Map<String, String> data) {
        String employeeName = data.get("employeeName");
        loginAsValidUser();

        PimEmployeeListPage employeeListPage = new PimEmployeeListPage(DriverFactory.getDriver())
                .open()
                .searchFor(employeeName);

        Assert.assertTrue(employeeListPage.isEmployeeInResults(employeeName),
                "The results table should contain '" + employeeName + "' but showed: "
                        + employeeListPage.getResultRowTexts());
        List<String> rows = employeeListPage.getResultRowTexts();
        Assert.assertFalse(rows.isEmpty(), "The results table should not be empty");
    }

    @Test(description = "TC5: Search for a non-existing employee in PIM",
            dataProvider = "nonExistingEmployeeData", dataProviderClass = TestDataProvider.class,
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Employee search")
    @Severity(SeverityLevel.NORMAL)
    public void searchForNonExistingEmployee(Map<String, String> data) {
        String employeeName = data.get("employeeName");
        loginAsValidUser();

        PimEmployeeListPage employeeListPage = new PimEmployeeListPage(DriverFactory.getDriver())
                .open()
                .searchFor(employeeName);

        Assert.assertTrue(employeeListPage.isNoRecordsFoundDisplayed(),
                "The 'No Records Found' message should be displayed for '" + employeeName + "'");
    }
}
