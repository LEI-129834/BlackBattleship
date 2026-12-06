package selenium129850;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;
import org.openqa.selenium.interactions.Actions;


import java.time.Duration;

/**
 * Page Object Class da user story 5: "Usar Big Missile".
 * <p>
 * Começa um jogo contra o robot, escolhe o Big Missile na barra de armas e dispara-o sobre uma
 * casa do tabuleiro. O resultado do jogo é aleatório (o robot também joga), por isso esta classe
 * só expõe o estado da barra de armas e nunca o desfecho das jogadas.
 * <p>
 * O jogo mostra um aviso de cookies (Google Funding Choices) num navegador sem sessão, e esse
 * aviso bloqueia os cliques na página. Por isso a classe aceita-o quando aparece: depois de
 * abrir a página, depois de começar o jogo e sempre que um clique for interceptado por ele.
 * <p>
 * Os localizadores do ecrã de jogo vêm da gravação do Selenium IDE (cenário UserStoryTest5).
 * O marcado com <b>CONFIRMAR</b> deve ser verificado com o Inspect Element.
 * <p>
 * A classe contém apenas operações sobre a página; as asserções ficam em {@link UserStory5Test}.
 */
public class UserStory5 {

    /** Endereço da página inicial do jogo, em inglês. */
    public static final String URL = "https://papergames.io/en/battleship";

    private static final Duration TIMEOUT = Duration.ofSeconds(15);
    private static final Duration COOKIES_AFTER_LOAD = Duration.ofSeconds(8);
    private static final Duration COOKIES_LATER = Duration.ofSeconds(3);
    private static final Duration NICKNAME_TIMEOUT = Duration.ofSeconds(5);
    private static final long PAUSE_MS = 700;

    private static final By PAGE_TITLE = By.cssSelector("h1");
    private static final By CONSENT_BUTTON = By.cssSelector(".fc-cta-consent > .fc-button-label");
    private static final By PLAY_VS_ROBOT =
            By.xpath("//button[.//span[normalize-space()='Play vs robot']]");
    private static final By NICKNAME_INPUT = By.cssSelector(".input-xl");
    private static final By NICKNAME_CONFIRM = By.cssSelector(".p-3 > .btn");
    private static final By WEAPON_BUTTONS = By.cssSelector(".weapon-button");

    /** CONFIRMAR: na gravação, o Big Missile foi o terceiro botão da barra de armas. */
    private static final By BIG_MISSILE = By.cssSelector(".weapon-button:nth-child(3)");
    private static final By BIG_MISSILE_ICON = By.cssSelector(".weapon-button:nth-child(3) > img");

    private static final By SELECTED_WEAPON = By.cssSelector(".is-selected");

    /** Casa do tabuleiro usada na gravação (linha 4, coluna 4). */
    private static final By TARGET_CELL = By.cssSelector("td.cell-4-4");
    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object sobre um navegador já aberto.
     *
     * @param driver o navegador usado nos testes
     */
    public UserStory5(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
    }

    /**
     * Abre a página inicial do jogo e aceita o aviso de cookies, se aparecer.
     */
    public void open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(PAGE_TITLE));
        acceptCookiesIfShown(COOKIES_AFTER_LOAD);
        pause();
    }

    /**
     * Começa um jogo contra o robot. Se o jogo pedir um nickname (navegador sem sessão),
     * escreve-o e confirma.
     *
     * @param nickname o nickname a usar, se o jogo o pedir
     */
    public void startGameAgainstRobot(String nickname) {
        click(PLAY_VS_ROBOT);
        pause();
        acceptCookiesIfShown(COOKIES_LATER);
        enterNicknameIfAsked(nickname);
        wait.until(ExpectedConditions.visibilityOfElementLocated(WEAPON_BUTTONS));
        pause();
    }

    /**
     * Indica se o Big Missile está visível na barra de armas.
     *
     * @return true se o botão do Big Missile estiver visível
     */
    public boolean isBigMissileAvailable() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(BIG_MISSILE)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Seleciona o Big Missile na barra de armas.
     */
    public void selectBigMissile() {
        click(BIG_MISSILE_ICON);
        pause();
    }

    /**
     * Indica se há uma arma marcada como selecionada.
     *
     * @return true se alguma arma estiver selecionada
     */
    public boolean isWeaponSelected() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(SELECTED_WEAPON));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Dispara a arma selecionada sobre a casa do tabuleiro usada no cenário.
     */

    public void fireAtTargetCell() {
        WebElement visibleTarget = wait.until(d -> {
            for (WebElement cell : d.findElements(TARGET_CELL)) {
                if (cell.isDisplayed()) {
                    return cell;
                }
            }
            return null;
        });

        new Actions(driver)
                .moveToElement(visibleTarget)
                .click()
                .perform();
        pause();
    }

    // ------------------------------------------------------------------

    /**
     * Clica num elemento. Se o aviso de cookies aparecer por cima e interceptar o clique,
     * aceita-o e tenta de novo.
     */
    private void click(By locator) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        } catch (ElementClickInterceptedException e) {
            acceptCookiesIfShown(COOKIES_LATER);
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        }
    }

    /**
     * Aceita o aviso de cookies se ele aparecer dentro do tempo indicado.
     *
     * @return true se o aviso apareceu e foi aceite
     */
    private boolean acceptCookiesIfShown(Duration timeout) {
        try {
            new WebDriverWait(driver, timeout)
                    .until(ExpectedConditions.elementToBeClickable(CONSENT_BUTTON)).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(CONSENT_BUTTON));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    private void enterNicknameIfAsked(String nickname) {
        try {
            WebElement input = new WebDriverWait(driver, NICKNAME_TIMEOUT)
                    .until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT));
            // se o aviso de cookies aparecer a meio, aceita-o antes de escrever
            acceptCookiesIfShown(Duration.ofSeconds(1));
            input.clear();
            input.sendKeys(nickname);
            click(NICKNAME_CONFIRM);
            pause();
        } catch (TimeoutException e) {
            // o jogo não pediu nickname: segue para o tabuleiro
        }
    }

    /** Pausa curta, para a execução se parecer com a de uma pessoa a jogar. */
    private void pause() {
        try {
            Thread.sleep(PAUSE_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}