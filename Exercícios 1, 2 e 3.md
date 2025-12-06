# 🚀 Atividade de Testes Automatizados com Selenium WebDriver

## ✅ Exercício 1 – Conceitos Fundamentais do Selenium

### 1. Componentes Principais do Selenium

Os três principais componentes do Selenium são:

* **Selenium WebDriver:** É o **coração** da suíte. É uma API que permite escrever scripts de teste que controlam diretamente o navegador (Chrome, Firefox, Edge, etc.) como se fosse um usuário real. É o componente utilizado para a **criação e execução** de testes de ponta a ponta. 
* **Selenium Grid:** É uma ferramenta que permite a **execução paralela e distribuída** de testes em múltiplas máquinas, sistemas operacionais e navegadores diferentes simultaneamente. Ele usa uma arquitetura **Hub-Node** para gerenciar a distribuição dos testes.
* **Selenium IDE (Integrated Development Environment):** É uma **extensão de navegador** que permite **gravar, editar e reproduzir** interações simples do usuário (fluxo de cliques e entradas). É ideal para prototipagem rápida e para usuários com pouca ou nenhuma experiência em programação.

### 2. Diferença entre WebDriver e Grid

| Característica | Selenium WebDriver | Selenium Grid |
| :--- | :--- | :--- |
| **Objetivo Principal** | Automatizar a interação de **um** usuário com a aplicação. | Distribuir e executar testes em **paralelo** em **múltiplos** ambientes. |
| **Escopo** | **Criação e execução** dos *scripts* de teste em um único ponto. | **Gerenciamento e distribuição** da execução dos testes. |
| **Uso Ideal** | Testes funcionais e de regressão em **um único ambiente**. | Testes de **regressão em larga escala** e testes de **compatibilidade (cross-browser)**. |

### 3. Vantagens e Limitações do Selenium IDE

#### **✅ Vantagens**

* **Fácil de Usar:** Não requer conhecimento de programação.
* **Prototipagem Rápida:** Criação de testes simples através da gravação de ações (*Record and Playback*).
* **Exportação de Código:** Pode exportar os testes gravados para diferentes linguagens (Java, Python), servindo como base para scripts mais complexos.

#### **❌ Limitações**

* **Fluxos Complexos:** Dificuldade em lidar com lógica de programação (condições, laços de repetição, manipulação de dados dinâmicos).
* **Relatórios Limitados:** Não possui recursos avançados nativos para geração de relatórios de testes.
* **Manutenção Frágil:** Os testes gravados tendem a ser difíceis de manter quando a interface do usuário muda frequentemente.

---

## ⚙️ Exercício 2 – Configuração do Ambiente para Testes com Selenium WebDriver

### 1. Passos para Configurar o Ambiente Java com Selenium WebDriver

1.  **Instalar o JDK (Java Development Kit):** Garantir que o Java esteja instalado.
2.  **Instalar e Configurar uma IDE:** Utilizar um ambiente de desenvolvimento como Eclipse ou IntelliJ IDEA.
3.  **Criar Projeto de Build:** Iniciar um projeto Maven ou Gradle para gerenciar dependências.
4.  **Adicionar Dependências:** Incluir a biblioteca principal do **Selenium WebDriver** (via `selenium-java`) e um *framework* de testes (ex: JUnit/TestNG) no arquivo de configuração (`pom.xml` ou `build.gradle`).
5.  **Configurar o WebDriver Manager:** Adicionar a dependência do WebDriver Manager para automatizar o gerenciamento dos drivers dos navegadores.

### 2. Importância do WebDriver Manager

O **WebDriver Manager** é crucial porque ele **automatiza a gestão dos drivers** (como ChromeDriver, GeckoDriver, etc.) necessários para que o Selenium se comunique com o navegador.

* Ele **elimina a necessidade** de baixar manualmente os executáveis dos drivers e configurar o `System.setProperty()` no código.
* Ele **verifica e baixa automaticamente** a versão correta do driver que corresponde à versão do navegador instalada na sua máquina, garantindo compatibilidade.
* Isso torna o projeto mais **portável** e **fácil de configurar** em diferentes ambientes de desenvolvimento.

### 3. Instalação e Configuração das Bibliotecas (Exemplo Maven)

1.  **Abrir o arquivo `pom.xml`**.
2.  **Adicionar as dependências** do Selenium WebDriver e do WebDriver Manager (usando as tags `<groupId>`, `<artifactId>` e `<version>`) dentro da *tag* `<dependencies>`:

    ```xml
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.x.x</version> 
    </dependency>

    <dependency>
        <groupId>io.github.bonigarcia</groupId>
        <artifactId>webdrivermanager</artifactId>
        <version>5.x.x</version> 
    </dependency>
    ```

3.  **Atualizar o Projeto Maven** na IDE para baixar e adicionar as bibliotecas ao *classpath*.

---

## 💻 Exercício 3 – Interação com Elementos Web

### Testes Escolhidos para Implementação (Exemplo)

Escolhemos a seguinte dupla, focando no ambiente `https://demo.prestashop.com/#/en/front`:

1.  **Contact Us Form** (Automatizar o envio de um formulário de contato)
2.  **Add Products in Cart** (Automatizar a adição de um produto ao carrinho)

### Desafios Encontrados na Interação com Elementos

A interação bem-sucedida com elementos no Selenium depende da correta **identificação** (localizadores) e do **estado** do elemento (visível, clicável, habilitado).

| Elemento | Desafios Comuns | Soluções com Selenium |
| :--- | :--- | :--- |
| **Campos de Texto** | Os campos podem estar invisíveis inicialmente (usar scroll), desabilitados, ou demorar a carregar. | Usar `sendKeys()` para preencher e `clear()` para limpar. Utilizar **esperas explícitas** (`WebDriverWait`) para garantir que o campo esteja **visível** e **habilitado** antes de interagir. |
| **Botões** | Pode haver botões sobrepostos, ou o clique pode não disparar a ação imediatamente, especialmente em aplicações Single Page Applications (SPA). | Usar `click()`. Em caso de falha, usar `JavascriptExecutor` para forçar o clique. Garantir que o botão esteja **clicável** usando `ExpectedConditions.elementToBeClickable()`. |
| **Pop-ups** | Pop-ups podem ser de dois tipos: **Alertas Nativos** (JavaScript) ou **Modais HTML**. Os modais podem ter IDs/classes dinâmicas. | Para **Alertas Nativos**: Alternar o foco do driver (`driver.switchTo().alert()`) e usar `accept()` ou `dismiss()`. Para **Modais HTML**: Tratá-lo como um elemento normal, usando *locators* mais robustos (`xpath`, `cssSelector`) e esperar que ele se torne **visível**. |