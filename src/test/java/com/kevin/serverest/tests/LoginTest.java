package com.kevin.serverest.tests;

import com.kevin.serverest.pages.CadastroPage;
import com.kevin.serverest.pages.LoginPage;
import com.kevin.serverest.utils.RandomUtils;
import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "TC-LOG-001 Login com credenciais válidas")
    public void deveLogarComUsuarioCadastrado() {
        LoginPage login = new LoginPage(driver).open(baseUrl);
        login.toCadastro();

        String nome = RandomUtils.uniqueName();
        String email = RandomUtils.uniqueEmail();
        String senha = "@Teste123";

        new CadastroPage(driver)
                .setNome(nome)
                .setEmail(email)
                .setSenha(senha)
                .submitCadastro();

        LoginPage freshLogin = new LoginPage(driver).open(baseUrl);
        freshLogin.setEmail(email)
             .setSenha(senha)
             .submitLogin();

        boolean naoEstaNaTelaLogin = !new LoginPage(driver).isOnPage();
        boolean indicioAreaLogada = new com.kevin.serverest.pages.HomePage(driver).waitAreaLogada();

        Assertions.assertThat(naoEstaNaTelaLogin && indicioAreaLogada)
                .as("Login deveria redirecionar para área autenticada")
                .isTrue();
    }
}