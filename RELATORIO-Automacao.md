# Relatório de Automação UI — ServeRest

## Visão Geral
- Objetivo: validar fluxos de cadastro e login do `front.serverest.dev` via testes automatizados de UI.
- Stack: Selenium 4 + TestNG + Allure, Java 17, Maven 3.9.9, WebDriverManager.
- Execução headless em `chrome` para integração contínua e geração do relatório Allure.

## Ferramentas e Versões
- Java: `17.0.16` (Eclipse Adoptium)
- Maven: `3.9.9` (embarcado em `.tools/maven`)
- Selenium: `4.24.0`
- TestNG: `7.10.2`
- Allure Maven Plugin: `2.12.0` (report `2.20.1`)

## Estrutura do Projeto
- Testes: `src/test/java/com/kevin/serverest/tests`
- Pages: `src/test/java/com/kevin/serverest/pages`
- Configuração: `src/test/resources/config.properties`
- Suite TestNG: `testng.xml`
- Relatórios: `target/allure-results` (brutos) e serviço local via `allure:serve`

## Como Executar os Testes
No diretório `c:\Projeto\automatizado\Automa-o-de-testes-Kevin--main`:

- Executar testes (headless):
  - `.\.tools\maven\apache-maven-3.9.9\bin\mvn.cmd test "-Dheadless=true"`
- Opcional para depuração visual:
  - `.\.tools\maven\apache-maven-3.9.9\bin\mvn.cmd test "-Dheadless=false"`
- Parâmetros úteis:
  - `-DbaseUrl=https://front.serverest.dev/`
  - `-Dbrowser=chrome`

Observação: se o `scripts/run-tests.ps1` falhar por política de execução do Windows, use os comandos Maven acima.

## Como Gerar e Servir o Relatório Allure
- Gerar e iniciar servidor local:
  - `.\.tools\maven\apache-maven-3.9.9\bin\mvn.cmd -DskipTests=true allure:serve`
- A saída do comando imprimirá a URL local, exemplo: `http://192.168.15.122:51599/`.

## Resultados do Último Run
Resumo: 3 passaram, 1 falhou, 1 quebrou.

- Passaram:
  - Cadastro válido e único — `com.kevin.serverest.tests.CadastroTest.deveCadastrarUsuarioComSucesso` (`src/test/java/com/kevin/serverest/tests/CadastroTest.java`)
    - Evidência: `target/allure-results/3488e07c-0225-48ae-9afb-4224aab81acb-result.json`
  - Cadastro com senha curta (negativo) — `com.kevin.serverest.tests.AuthNegativeTest.cadastroSenhaFracaDeveFalhar` (`src/test/java/com/kevin/serverest/tests/AuthNegativeTest.java:40`)
    - Evidência: `target/allure-results/72ba6893-8ccc-46ce-8d3c-70889de68b65-result.json`
  - Login inválido (negativo) — `com.kevin.serverest.tests.AuthNegativeTest.loginCredenciaisInvalidas` (`src/test/java/com/kevin/serverest/tests/AuthNegativeTest.java:61`)
    - Evidência: `target/allure-results/2ab74617-30d7-4584-8e60-dff86d4e6810-result.json`

- Falhou:
  - Login com credenciais válidas — `com.kevin.serverest.tests.LoginTest.deveLogarComUsuarioCadastrado` (`src/test/java/com/kevin/serverest/tests/LoginTest.java:36`)
    - Motivo: asserção indicando ausência de redirecionamento para área autenticada.

- Quebrou:
  - Cadastro com e-mail já existente — `com.kevin.serverest.tests.AuthNegativeTest.cadastroEmailDuplicadoDeveFalhar` (`src/test/java/com/kevin/serverest/tests/AuthNegativeTest.java:12`)
    - Motivo: timeout esperando visibilidade do campo "Nome" (Selenium Wait); ver `target/allure-results/965088e3-28d9-4882-9d37-730d2f8c5f1c-result.json`.

## Observações Técnicas
- Logs de Selenium indicam incompatibilidade CDP com Chrome 142 (mensagens `Unable to find CDP implementation matching 142`).
  - Mitigações: alinhar versão do Chrome/ChromeDriver com Selenium 4.24.0; se usar CDP, adicionar `selenium-devtools` compatível (ex.: `org.seleniumhq.selenium:selenium-devtools-v142:4.24.0`).
- Em `LoginTest.java:31-36` a verificação combina `isOnPage()` e `waitAreaLogada()`; revisar os seletores e sincronização.
- Em fluxos de cadastro, revisar localizadores do campo "Nome" e uso de `WaitUtils` para evitar timeouts em transições.

## Próximos Passos Recomendados
- Revisar e robustecer seletores e esperas explícitas nas pages (`LoginPage`, `CadastroPage`, `HomePage`).
- Fixar versão de Chrome/ChromeDriver para estabilidade e eliminar avisos de CDP.
- Capturar screenshots e page source em falhas para enriquecer o Allure.
- Parametrizar `headless` e `baseUrl` via pipeline CI para diferentes ambientes.

## Referências de Código
- Teste de login válido: `src/test/java/com/kevin/serverest/tests/LoginTest.java:11-37` (asserção em `:36`)
- Negativos (e-mail duplicado): `src/test/java/com/kevin/serverest/tests/AuthNegativeTest.java:11-38`
- Negativos (senha fraca): `src/test/java/com/kevin/serverest/tests/AuthNegativeTest.java:40-59`
- Negativos (login inválido): `src/test/java/com/kevin/serverest/tests/AuthNegativeTest.java:61-74`
- Config carregando `config.properties`: `src/test/java/com/kevin/serverest/config/Config.java:20-32`
- Suite TestNG e listeners Allure: `testng.xml:3-12`