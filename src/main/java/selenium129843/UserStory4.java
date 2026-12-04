package selenium129843;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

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

    /** Localizador CSS do botão "Play vs Robot". */
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn > .front");

    /** Localizador CSS do campo de texto para inserir o nickname (caso apareça). */
    private final By nicknameInput = By.cssSelector(".input-xl");

    /** Localizador CSS do botão para confirmar o nickname. */
    private final By confirmNicknameButton = By.cssSelector(".p-3 > .btn");

    /** Localizador CSS/XPath do botão para confirmar a posição dos navios e começar a partida. */
    private final By startBattleButton = By.cssSelector("app-battleship-setup button.btn-primary, app-battleship-setup .btn");

    /** Localizador CSS das células clicáveis do tabuleiro adversário (incluindo classe hover). */
    private final By opponentBoardCell = By.cssSelector("app-battleship-board td, .hover");

    /**
     * Construtor da Page Object Class selenium129843.UserStory4.
     *
     * @param driver Instância ativa do Selenium WebDriver.
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página principal do jogo Batalha Naval no navegador.
     */
    public void openPage() {
        driver.get(PAGE_URL);
    }

    /**
     * Inicia o modo contra o robot e preenche o nickname caso o diálogo de convidado seja apresentado.
     *
     * @param nickname Nome de utilizador a utilizar na partida.
     */
    public void startGameAgainstRobot(String nickname) {
        WebElement robotBtn = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        robotBtn.click();

        List<WebElement> inputs = driver.findElements(nicknameInput);
        if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
            inputs.get(0).clear();
            inputs.get(0).sendKeys(nickname);
            wait.until(ExpectedConditions.elementToBeClickable(confirmNicknameButton)).click();
        }
    }

    /**
     * Confirma a disposição da frota no ecrã de preparação, caso o botão de início esteja presente.
     */
    public void confirmFleetSetupIfPresent() {
        List<WebElement> startButtons = driver.findElements(startBattleButton);
        for (WebElement btn : startButtons) {
            if (btn.isDisplayed() && btn.isEnabled()) {
                btn.click();
                break;
            }
        }
    }

    /**
     * Efetua um disparo simples clicando numa célula disponível do tabuleiro adversário.
     */
    public void fireSingleShot() {
        WebElement cell = wait.until(ExpectedConditions.elementToBeClickable(opponentBoardCell));
        cell.click();
    }

    /**
     * Verifica se o tabuleiro de jogo permanece visível após o disparo.
     *
     * @return {@code true} se existirem células do tabuleiro visíveis no ecrã; {@code false} caso contrário.
     */
    public boolean isBoardActive() {
        return !driver.findElements(opponentBoardCell).isEmpty();
    }
}
