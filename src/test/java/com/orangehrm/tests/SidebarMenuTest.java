package com.orangehrm.tests;

import com.orangehrm.components.SidebarComponent;
import com.orangehrm.driver.DriverFactory;
import com.orangehrm.utils.RetryAnalyzer;
import com.orangehrm.utils.TestDataProvider;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Epic("OrangeHRM QA Assignment")
@Feature("Global UI - Sidebar")
public class SidebarMenuTest extends BaseTest {

    @Test(description = "TC11: Verify the sidebar menu items",
            dataProvider = "sidebarMenuData", dataProviderClass = TestDataProvider.class,
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Sidebar navigation")
    @Severity(SeverityLevel.NORMAL)
    public void verifySidebarMenu(Map<String, String> data) {
        loginAsValidUser();

        List<String> actualItems = new SidebarComponent(DriverFactory.getDriver()).getMenuItems();
        List<String> expectedItems = Arrays.asList(data.get("expectedItems").split(","));

        log.info("Sidebar items found: {}", actualItems);
        for (String expectedItem : expectedItems) {
            Assert.assertTrue(actualItems.contains(expectedItem.trim()),
                    "The sidebar should contain '" + expectedItem.trim() + "' but showed: " + actualItems);
        }
    }
}
