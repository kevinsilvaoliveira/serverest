# ServeRest UI Tests (Java)

Automação de testes de interface (cadastro e login) para `https://front.serverest.dev/`, escrita em Java (Maven, Selenium, TestNG).

## Pré-requisitos

- Java 17+
- Maven 3.8+
- Navegador Google Chrome instalado

> Os binários do ChromeDriver são gerenciados automaticamente via WebDriverManager.

## Como executar

1. No diretório do projeto, rode:

```
mvn test
```

2. Parâmetros opcionais (via propriedades do sistema ou variáveis de ambiente):

- `-DbaseUrl=https://front.serverest.dev/` (padrão já definido)
- `-Dbrowser=chrome`
- `-Dheadless=true` para rodar sem abrir janela do navegador

Exemplo:

```
mvn test -Dheadless=true
```

### Relatórios Allure

- Para gerar e abrir o relatório Allure após os testes:

```
mvn allure:serve
```

- Resultados brutos ficam em `target/allure-results` e o relatório será servido em `http://localhost:PORT`.

### Screenshots em falhas

- Em caso de falha, o listener `AllureTestListener` captura uma screenshot e anexa ao relatório Allure, junto da URL atual e mensagem de erro.

## Estrutura

- `pom.xml` – dependências e plugins
- `testng.xml` – suíte de testes
- `src/test/resources/config.properties` – configurações padrão
- `src/test/java/com/kevin/serverest/pages` – Page Objects (Login, Cadastro)
- `src/test/java/com/kevin/serverest/tests` – Testes (CadastroTest, LoginTest)
- `src/test/java/com/kevin/serverest/utils` – utilitários (esperas, dados aleatórios)

## Escopo atual

- Cadastro de usuário
- Login com usuário recém-cadastrado
- Cenários negativos: email duplicado, senha fraca, login inválido

## Notas

- Os seletores foram escritos de forma resiliente (labels/textos), para reduzir acoplamento com atributos específicos.
- Caso a aplicação mude textos visíveis, ajuste os seletores em `pages/`.
- Allure já está integrado via TestNG Listener no `testng.xml`.