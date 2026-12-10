package com.orangehrm.components;

import com.orangehrm.config.ConfigReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;


public class FooterComponent {

    private static final By FOOTER = By.cssSelector(".oxd-layout-footer");
    private static final By BRANDING_LINK = By.cssSelector(".oxd-layout-footer a");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public FooterComponent(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait")));
    }

    @Step("Scroll to the footer")
    public FooterComponent scrollToFooter() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        wait.until(ExpectedConditions.presenceOfElementLocated(FOOTER));
        return this;
    }

    @Step("Read the footer text")
    public String getFooterText() {
        WebElement footer = wait.until(ExpectedConditions.presenceOfElementLocated(FOOTER));
        return footer.getText().replaceAll("\\s+", " ").trim();
    }


    @Step("Click the 'OrangeHRM, Inc' link and read the new tab URL")
    public String clickBrandingLinkAndGetNewTabUrl() {
        Set<String> windowsBefore = driver.getWindowHandles();
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(BRANDING_LINK));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", link);
        link.click();

        wait.until(d -> d.getWindowHandles().size() > windowsBefore.size());

        String originalWindow = driver.getWindowHandle();
        String newWindow = driver.getWindowHandles().stream()
                .filter(handle -> !windowsBefore.contains(handle))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("The branding link did not open a new tab"));

        driver.switchTo().window(newWindow);
        wait.until(d -> d.getCurrentUrl() != null && !d.getCurrentUrl().equals("about:blank"));
        String newTabUrl = driver.getCurrentUrl();
        driver.close();
        driver.switchTo().window(originalWindow);
        return newTabUrl;
    }
}
