package com.kevin.serverest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    // Locators robustos baseados em texto/labels
    private final By emailInput = By.xpath("//input[@type='email']");
    private final By senhaInput = By.xpath("//input[@type='password']");
    private final By entrarButton = By.xpath("//button[@type='submit' or normalize-space()='Entrar' or contains(.,'Entrar')]");
    private final By cadastroLink = By.xpath("//a[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'cadastre-se') or contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'cadastro') or contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'registr') or contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'criar') or contains(@href,'cadast') or contains(@href,'regist') or contains(@href,'sign')] | //button[contains(.,'Cadastro') or contains(.,'Cadastre') or contains(.,'Registrar') or contains(.,'Criar')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open(String baseUrl) {
        driver.get(baseUrl);
        acceptCookiesIfPresent();
        return this;
    }

    public LoginPage setEmail(String email) {
        type(emailInput, email);
        return this;
    }

    public LoginPage setSenha(String senha) {
        type(senhaInput, senha);
        return this;
    }

    public void submitLogin() {
        acceptCookiesIfPresent();
        click(entrarButton);
    }

    public void goToCadastro() {
        acceptCookiesIfPresent();
        click(cadastroLink);
    }

    public com.kevin.serverest.pages.HomePage login() {
        acceptCookiesIfPresent();
        click(entrarButton);
        return new com.kevin.serverest.pages.HomePage(driver);
    }

    public com.kevin.serverest.pages.CadastroPage toCadastro() {
        acceptCookiesIfPresent();
        click(cadastroLink);
        return new com.kevin.serverest.pages.CadastroPage(driver);
    }

    public boolean isOnPage() {
        return exists(entrarButton);
    }
}