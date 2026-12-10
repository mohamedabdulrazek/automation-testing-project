package com.orangehrm.tests;

import com.orangehrm.components.FooterComponent;
import com.orangehrm.driver.DriverFactory;
import com.orangehrm.utils.RetryAnalyzer;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("OrangeHRM QA Assignment")
@Feature("Global UI - Footer")
public class FooterBrandingTest extends BaseTest {

    @Test(description = "TC10: Verify the footer branding and the OrangeHRM, Inc link",
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Footer branding link")
    @Severity(SeverityLevel.NORMAL)
    public void verifyFooterBrandingLink() {
        loginAsValidUser();

        FooterComponent footer = new FooterComponent(DriverFactory.getDriver()).scrollToFooter();
        String footerText = footer.getFooterText();

        Assert.assertTrue(footerText.contains("OrangeHRM, Inc"),
                "The footer should contain 'OrangeHRM, Inc' but was: " + footerText);

        String newTabUrl = footer.clickBrandingLinkAndGetNewTabUrl();
        Assert.assertTrue(newTabUrl.contains("orangehrm.com"),
                "The branding link should open orangehrm.com but opened: " + newTabUrl);
    }
}
