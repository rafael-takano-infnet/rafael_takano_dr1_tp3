package com.example.tests;

import com.example.base.BaseTest;
import com.example.pages.LoginPage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest extends BaseTest {

    // Credenciais de teste
    private final String USUARIO_CORRETO = "student";
    private final String SENHA_CORRETA = "Password123";

    @Test
    public void testSuccessfulLogin() {
        // 1. Inicializar o Page Object
        LoginPage loginPage = new LoginPage(driver);

        // 2. Navegar para a URL (método herdado de BaseTest)
        driver.get(LOGIN_URL);

        // 3. Realizar a ação de login usando o método do Page Object
        loginPage.login(USUARIO_CORRETO, SENHA_CORRETA);

        // --- Asserções (Validação) ---

        // 4. (Exercício 4.1) Verificar a URL após a submissão
        String actualUrl = driver.getCurrentUrl();
        assertEquals(LOGIN_SUCCESS_URL, actualUrl,
                "A URL atual não corresponde à URL de sucesso esperada.");

        // 5. Verificar a mensagem de sucesso
        String actualMessage = loginPage.getSuccessMessageText();
        assertEquals("Logged In Successfully", actualMessage,
                "A mensagem de sucesso não foi exibida corretamente.");
    }
}