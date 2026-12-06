package selenium129843;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário UserStoryTest3 (Definir o Nickname).
 * Encapsula os localizadores e as interações necessárias para introduzir e confirmar
 * o nome de utilizador na aplicação web de Batalha Naval.
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** URL base da aplicação web de Batalha Naval. */
    private static final String PAGE_URL = "https://papergames.io/en/battleship";

    /** Localizador do botão de aceitação de cookies do papergames.io. */
    private final By acceptCookiesButton = By.xpath(
            "//button[contains(@class,'fc-cta-consent') or contains(.,'Consent') or contains(.,'Accept') or contains(.,'Agree')]"
    );

    /** Localizador CSS da opção de jogo que abre o diálogo de registo de convidado. */
    private final By gameOptionButton = By.cssSelector(".w-100:nth-child(1) .flex-grow-1");

    /** Localizador CSS do campo de texto para inserir o nickname. */
    private final By nicknameInput = By.cssSelector(".input-xl");

    /** Localizador CSS do botão para aprovar/submeter o nickname. */
    private final By confirmNicknameButton = By.cssSelector(".p-3 > .btn");

    /**
     * Construtor da Page Object Class {@link UserStory3}.
     *
     * @param driver Instância ativa do Selenium WebDriver.
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo Batalha Naval no navegador e aceita o banner de cookies caso apareça.
     */
    public void openPage() {
        driver.get(PAGE_URL);
        acceptCookiesIfPresent();
    }

    /**
     * Fecha o banner de consentimento de cookies caso esteja visível no ecrã.
     */
    public void acceptCookiesIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));
            WebElement cookieButton = shortWait.until(ExpectedConditions.elementToBeClickable(acceptCookiesButton));
            cookieButton.click();
        } catch (Exception ignored) {
            // O banner de cookies não surgiu nesta execução; prossegue normalmente
        }
    }

    /**
     * Seleciona a opção de jogo na página inicial para aceder ao formulário de nickname.
     */
    public void selectGameOption() {
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(gameOptionButton));
        option.click();
    }

    /**
     * Introduz o nickname pretendido no campo de texto do diálogo de registo.
     *
     * @param nickname Nome de utilizador a definir.
     */
    public void enterNickname(String nickname) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
        input.clear();
        input.sendKeys(nickname);
    }

    /**
     * Clica no botão para confirmar e aprovar o nickname introduzido.
     */
    public void confirmNickname() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(confirmNicknameButton));
        button.click();
    }

    /**
     * Verifica se o diálogo de inserção de nickname desapareceu após a confirmação.
     *
     * @return {@code true} se o campo de nickname já não estiver visível; {@code false} caso contrário.
     */
    public boolean isNicknameConfirmed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(nicknameInput));
    }
}