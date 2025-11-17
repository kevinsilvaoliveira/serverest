package com.kevin.serverest.tests;

import com.kevin.serverest.pages.CadastroPage;
import com.kevin.serverest.pages.LoginPage;
import com.kevin.serverest.utils.RandomUtils;
import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;

public class AuthNegativeTest extends BaseTest {

    @Test(description = "TC-CAD-002 Cadastro com e-mail já existente")
    public void cadastroEmailDuplicadoDeveFalhar() {
        LoginPage login = new LoginPage(driver).open(baseUrl);
        new LoginPage(driver).open(baseUrl).toCadastro();

        String nome = RandomUtils.uniqueName();
        String email = RandomUtils.uniqueEmail();
        String senha = "@Teste123";

        // 1º cadastro (sucesso esperado)
        new CadastroPage(driver)
                .setNome(nome)
                .setEmail(email)
                .setSenha(senha)
                .submitCadastro();

        login.toCadastro();
        CadastroPage cadastro = new CadastroPage(driver)
                .setNome(RandomUtils.uniqueName())
                .setEmail(email)
                .setSenha(senha);
        cadastro.submitCadastro();

        boolean falhaIndicada = cadastro.toastAppears() || cadastro.textAppears("cadastr") || cadastro.textAppears("email") || cadastro.textAppears("já");
        Assertions.assertThat(falhaIndicada)
                .as("Esperava mensagem de falha ao tentar cadastrar email já existente")
                .isTrue();
    }

    @Test(description = "TC-CAD-004 Cadastro com senha curta (3 caracteres)")
    public void cadastroSenhaFracaDeveFalhar() {
        LoginPage login = new LoginPage(driver).open(baseUrl);
        login.goToCadastro();

        String nome = RandomUtils.uniqueName();
        String email = RandomUtils.uniqueEmail();
        String senhaFraca = "123"; // senha curta

        CadastroPage cadastroFraco = new CadastroPage(driver)
                .setNome(nome)
                .setEmail(email)
                .setSenha(senhaFraca);
        cadastroFraco.submitCadastro();

        boolean validaMensagem = cadastroFraco.toastAppears() || cadastroFraco.textAppears("senha") || cadastroFraco.textAppears("mín") || cadastroFraco.textAppears("inválida");
        Assertions.assertThat(validaMensagem)
                .as("Esperava mensagem de validação indicando senha inválida")
                .isTrue();
    }

    @Test(description = "TC-LOG-003 Login com usuário inexistente")
    public void loginCredenciaisInvalidas() {
        LoginPage login = new LoginPage(driver).open(baseUrl);
        login.setEmail(RandomUtils.uniqueEmail())
             .setSenha("senhaErrada!")
             .submitLogin();

        boolean continuaNaTelaLogin = login.isOnPage();
        boolean mostraErro = login.toastAppears() || login.textAppears("Email") || login.textAppears("senha") || login.textAppears("inválida") || login.textAppears("não");

        Assertions.assertThat(continuaNaTelaLogin && mostraErro)
                .as("Login inválido deveria manter na tela e exibir erro")
                .isTrue();
    }
}