package com.kevin.serverest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By logoutButton = By.xpath("//button[contains(.,'Sair') or contains(.,'Logout')]");
    private final By appShell = By.xpath("//nav | //aside | //header[contains(.,'ServeRest')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isAreaLogada() {
        return exists(logoutButton) || exists(appShell);
    }

    public boolean waitAreaLogada() {
        try {
            wait.visible(logoutButton);
            return true;
        } catch (Exception ignored) {}
        try {
            wait.present(appShell);
            return true;
        } catch (Exception ignored) {}
        return false;
    }
}