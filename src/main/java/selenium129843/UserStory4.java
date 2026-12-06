package selenium129843;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário UserStoryTest4 (Disparar o tiro simples).
 * Encapsula os localizadores e as interações necessárias para iniciar uma partida
 * e efetuar um disparo numa célula do tabuleiro adversário.
 */
public class UserStory4 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** URL base da aplicação web de Batalha Naval. */
    private static final String PAGE_URL = "https://papergames.io/en/battleship";

    /** Localizador do botão de aceitação de cookies do papergames.io. */
    private final By acceptCookiesButton = By.xpath(
            "//button[contains(@class,'fc-cta-consent') or contains(.,'Consent') or contains(.,'Accept') or contains(.,'Agree')]"
    );

    /** Localizador CSS do botão "Play vs Robot". */
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn > .front");

    /** Localizador CSS do campo de texto para inserir o nickname (caso apareça). */
    private final By nicknameInput = By.cssSelector(".input-xl");

    /** Localizador CSS do botão para confirmar o nickname. */
    private final By confirmNicknameButton = By.cssSelector(".p-3 > .btn");

    /** Localizador XPath do botão de confirmação da frota (botão verde com ícone de visto). */
    private final By startBattleButton = By.xpath(
            "//button[contains(@class,'btn-success') or .//*[contains(@class,'fa-check')]]"
    );

    /** Localizador XPath das células do tabuleiro adversário (segunda tabela no ecrã de batalha). */
    private final By opponentBoardCell = By.xpath("(//table)[2]//td");

    /**
     * Construtor da Page Object Class {@link UserStory4}.
     *
     * @param driver Instância ativa do Selenium WebDriver.
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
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
     * Inicia o modo contra o robot e preenche o nickname caso o diálogo de convidado seja apresentado.
     *
     * @param nickname Nome de utilizador a utilizar na partida.
     */
    public void startGameAgainstRobot(String nickname) {
        WebElement robotBtn = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        robotBtn.click();

        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));
            WebElement input = shortWait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
            input.clear();
            input.sendKeys(nickname);
            shortWait.until(ExpectedConditions.elementToBeClickable(confirmNicknameButton)).click();
        } catch (Exception ignored) {
            // O diálogo de nickname não apareceu; segue diretamente para a preparação da frota
        }
    }

    /**
     * Aguarda e clica no botão de confirmação da frota para iniciar a batalha.
     */
    public void confirmFleetSetupIfPresent() {
        try {
            WebDriverWait setupWait = new WebDriverWait(driver, Duration.ofSeconds(8));
            WebElement startBtn = setupWait.until(ExpectedConditions.elementToBeClickable(startBattleButton));
            startBtn.click();
        } catch (Exception ignored) {
            // O botão de confirmação já não está presente ou a batalha iniciou automaticamente
        }
    }

    /**
     * Move o cursor sobre uma célula do tabuleiro adversário e efetua um disparo simples.
     */
    public void fireSingleShot() {
        WebElement cell = wait.until(ExpectedConditions.elementToBeClickable(opponentBoardCell));
        new Actions(driver).moveToElement(cell).click().perform();
    }

    /**
     * Verifica se o tabuleiro de jogo permanece visível após o disparo.
     *
     * @return {@code true} se existirem células do tabuleiro adversário visíveis; {@code false} caso contrário.
     */
    public boolean isBoardActive() {
        return !driver.findElements(opponentBoardCell).isEmpty();
    }
}