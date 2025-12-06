package com.example.tests;

import com.example.base.BaseTest;
import com.example.pages.ContactUsPage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContactUsTest extends BaseTest {

    // Dados de teste
    private final String TEST_EMAIL = "teste_automacao@exemplo.com";
    private final String TEST_MESSAGE = "Este é um teste automatizado do formulário de contato.";
    private final String EXPECTED_SUBJECT = "Customer service"; // Opção no dropdown

    @Test
    public void testSuccessfulContactFormSubmission() {
        ContactUsPage contactPage = new ContactUsPage(driver);

        // 1. Navegar para a URL base da loja (Com o iframe)
        driver.get(LOJA_URL_BASE);

        // 2. Entrar no formulário de contato (Inclui espera do loading e switch to
        // iframe)
        contactPage.navigateToContactForm();

        // 3. Preenchimento do Formulário
        contactPage.selectSubject(EXPECTED_SUBJECT);
        contactPage.enterEmail(TEST_EMAIL);
        contactPage.enterMessage(TEST_MESSAGE);

        // 4. Enviar o formulário
        contactPage.clickSend();

        // 5. Validação da Mensagem de Sucesso
        String actualMessage = contactPage.getSuccessMessageText();

        // A mensagem deve conter "Your message has been successfully sent"
        assertTrue(actualMessage.contains("Your message has been successfully sent"),
                "A mensagem de sucesso não foi encontrada após o envio do formulário.");
    }
}