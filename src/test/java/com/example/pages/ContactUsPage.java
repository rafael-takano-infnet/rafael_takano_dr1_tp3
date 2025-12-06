package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class ContactUsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Localizadores
    private By loadingMessage = By.id("loadingMessage"); // Fora do iframe
    private By iframeId = By.id("framelive"); // O ID correto do iframe

    // Elementos DENTRO do iframe:
    private By contactUsLink = By.xpath("//div[contains(@class, 'user-info')]//a[@title='Contact us']");
    private By subjectDropdown = By.id("id_contact");
    private By emailField = By.id("email");
    private By messageArea = By.id("message");
    private By sendButton = By.xpath("//button[normalize-space()='Send']");
    private By successAlert = By.xpath("//div[@id='content-wrapper']//div[@class='alert alert-success']");

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        // Aumentado o tempo de espera para lidar com o carregamento intencional
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    /**
     * Navega para o formulário: Espera o loading screen sumir, alterna para o
     * iframe e clica no link.
     */
    public void navigateToContactForm() {
        // 1. ESPERA LOADING: Aguarda a tela de carregamento principal (FORA do iframe)
        // desaparecer
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingMessage));

        // 2. ALTERNAR FOCO: Espera o iframe estar disponível e muda o foco para DENTRO
        // dele
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframeId));

        // 3. CLICAR: Espera o link "Contact us" (AGORA DENTRO do iframe) estar clicável
        // e interage
        WebElement contactLink = wait.until(ExpectedConditions.elementToBeClickable(contactUsLink));
        contactLink.click();

        // 4. VALIDAÇÃO DE PÁGINA: Espera o formulário de contato carregar (validando a
        // presença do dropdown)
        wait.until(ExpectedConditions.visibilityOfElementLocated(subjectDropdown));
    }

    /**
     * Seleciona uma opção no dropdown.
     */
    public void selectSubject(String subjectName) {
        WebElement dropdownElement = driver.findElement(subjectDropdown);
        Select select = new Select(dropdownElement);
        select.selectByVisibleText(subjectName);
    }

    /**
     * Preenche o campo de e-mail.
     */
    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    /**
     * Preenche a área de mensagem.
     */
    public void enterMessage(String message) {
        driver.findElement(messageArea).sendKeys(message);
    }

    /**
     * Clica no botão de enviar.
     */
    public void clickSend() {
        driver.findElement(sendButton).click();
    }

    /**
     * Obtém a mensagem de sucesso após o envio.
     */
    public String getSuccessMessageText() {
        WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(successAlert));
        return alert.getText();
    }
}