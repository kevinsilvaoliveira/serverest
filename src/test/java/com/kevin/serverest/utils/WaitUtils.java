package com.kevin.serverest.utils;

import com.kevin.serverest.config.Config;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.explicitWaitSeconds()));
    }

    public WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement present(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public boolean textAppears(String text) {
        try {
            return wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(normalize-space(.), '" + text + "')]")),
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".Toastify__toast, [role='alert'], .alert, .error, .toast"))
            )) != null;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean toastAppears() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".Toastify__toast, [role='alert'], .alert, .toast")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void urlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    public boolean exists(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException ex) {
            return false;
        }
    }

    public void clickWhenClickable(By locator) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        el.click();
    }
}