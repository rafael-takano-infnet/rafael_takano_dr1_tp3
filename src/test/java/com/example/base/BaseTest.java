package com.example.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    protected WebDriver driver;

    // URL BASE DA LOJA: Usa a URL que contém o iframe e o loading screen.
    protected final String LOJA_URL_BASE = "https://demo.prestashop.com/#/en/front";

    // URLs de Login (mantidas para o Exercício 4)
    protected final String LOGIN_URL = "https://practicetestautomation.com/practice-test-login/";
    protected final String LOGIN_SUCCESS_URL = "https://practicetestautomation.com/logged-in-successfully/";

    @BeforeEach
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    public void navigateTo(String url) {
        driver.get(url);
    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}