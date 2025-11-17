package com.kevin.serverest.tests;

import com.kevin.serverest.pages.CadastroPage;
import com.kevin.serverest.pages.LoginPage;
import com.kevin.serverest.utils.RandomUtils;
import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;

public class CadastroTest extends BaseTest {

    @Test(description = "TC-CAD-001 Cadastro com dados válidos e únicos")
    public void deveCadastrarUsuarioComSucesso() {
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

        boolean loginVisivel = new LoginPage(driver).open(baseUrl).isOnPage();

        Assertions.assertThat(loginVisivel)
                .as("Esperava retornar à tela de login após cadastro")
                .isTrue();
    }
}