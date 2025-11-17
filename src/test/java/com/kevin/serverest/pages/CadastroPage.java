package com.kevin.serverest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CadastroPage extends BasePage {

    private final By nomeInput = By.xpath("//input[not(@type='email') and not(@type='password') and (ancestor::label[contains(.,'Nome')] or @name='nome' or @id='nome')]");
    private final By emailInput = By.xpath("//input[@type='email' or @name='email' or @id='email']");
    private final By senhaInput = By.xpath("//input[@type='password' or @name='password' or @id='password']");
    private final By cadastrarButton = By.xpath("//button[normalize-space()='Cadastrar' or contains(.,'Cadastrar')]");

    public CadastroPage(WebDriver driver) {
        super(driver);
    }

    public CadastroPage setNome(String nome) {
        type(nomeInput, nome);
        return this;
    }

    public CadastroPage setEmail(String email) {
        type(emailInput, email);
        return this;
    }

    public CadastroPage setSenha(String senha) {
        type(senhaInput, senha);
        return this;
    }

    public void submitCadastro() {
        click(cadastrarButton);
    }

    public boolean isOnPage() {
        return exists(cadastrarButton);
    }

    public com.kevin.serverest.pages.LoginPage cadastrar() {
        click(cadastrarButton);
        return new com.kevin.serverest.pages.LoginPage(driver);
    }
}