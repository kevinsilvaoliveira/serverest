package com.kevin.serverest.pages;

import com.kevin.serverest.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WaitUtils wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    protected void type(By locator, String text) {
        WebElement el = wait.visible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected void click(By locator) {
        wait.clickWhenClickable(locator);
    }

    public boolean exists(By locator) {
        return wait.exists(locator);
    }

    public boolean textAppears(String text) {
        return wait.textAppears(text);
    }

    public boolean toastAppears() {
        return wait.toastAppears();
    }

    protected void acceptCookiesIfPresent() {
        try {
            java.util.List<org.openqa.selenium.WebElement> buttons = driver.findElements(org.openqa.selenium.By.cssSelector("#onetrust-accept-btn-handler, .ot-sdk-button, .cookie-accept, .fc-accept, .btn-accept, [aria-label='accept'], [data-accept]"));
            if (!buttons.isEmpty()) {
                buttons.get(0).click();
            }
        } catch (Exception ignored) {}
    }
}