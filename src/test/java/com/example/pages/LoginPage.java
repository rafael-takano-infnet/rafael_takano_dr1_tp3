package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    // 1. Localizadores (Locators) dos elementos
    // By é um localizador estático que referencia o elemento
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By submitButton = By.id("submit");

    // Opcional: Localizador para a mensagem de erro/sucesso na página
    private By successMessage = By.className("post-title");

    // Construtor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // 2. Métodos de Ação (Ações do Usuário)

    /**
     * Preenche o campo de usuário.
     */
    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    /**
     * Preenche o campo de senha.
     */
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    /**
     * Clica no botão de submissão do formulário.
     * Retorna a própria LoginPage para permitir encadeamento de ações.
     */
    public void clickSubmitButton() {
        driver.findElement(submitButton).click();
    }

    /**
     * Combina as ações para realizar o login completo.
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickSubmitButton();
    }

    /**
     * Obtém o texto da mensagem na página (usada para sucesso ou erro).
     */
    public String getSuccessMessageText() {
        return driver.findElement(successMessage).getText();
    }
}