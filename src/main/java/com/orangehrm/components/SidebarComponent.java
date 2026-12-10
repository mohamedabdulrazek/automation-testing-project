package com.orangehrm.components;

import com.orangehrm.config.ConfigReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;


public class SidebarComponent {

    private static final By MENU_ITEM_NAMES = By.cssSelector(".oxd-main-menu-item--name");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public SidebarComponent(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait")));
    }

    @Step("Click the sidebar menu item ''{0}''")
    public void clickMenu(String menuName) {
        By menuItem = By.xpath("//span[contains(@class,'oxd-main-menu-item--name') and normalize-space()='"
                + menuName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(menuItem)).click();
    }

    @Step("Read the sidebar menu items")
    public List<String> getMenuItems() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(MENU_ITEM_NAMES));
        List<WebElement> items = driver.findElements(MENU_ITEM_NAMES);
        return items.stream()
                .map(item -> item.getText().trim())
                .filter(text -> !text.isEmpty())
                .collect(Collectors.toList());
    }
}
