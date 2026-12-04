package selenium129850;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da user story 6: "Abandonar / Reiniciar Partida".
 * <p>
 * Começa um jogo contra o robot, abandona-o e confirma a decisão no diálogo. Depois de
 * abandonar, o jogo volta ao ecrã inicial (onde reaparece o botão "Play vs robot"), que é
 * o que a gravação do cenário UserStoryTest6 mostra.
 * <p>
 * O jogo mostra um aviso de cookies (Google Funding Choices) num navegador sem sessão, e esse
 * aviso bloqueia os cliques na página. Por isso a classe aceita-o quando aparece: depois de
 * abrir a página, depois de começar o jogo e sempre que um clique for interceptado por ele.
 * <p>
 * O localizador marcado com <b>CONFIRMAR</b> é genérico (foi o primeiro {@code .btn} que a
 * gravação encontrou) e deve ser substituído por um mais específico, obtido com o Inspect Element.
 * <p>
 * A classe contém apenas operações sobre a página; as asserções ficam em {@link UserStory6Test}.
 */
public class UserStory6 {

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

    /** CONFIRMAR: na gravação foi o primeiro elemento {@code .btn} do jogo (botão de abandonar). */
    private static final By ABANDON_BUTTON = By.cssSelector(".btn");

    /** Botão de confirmação do diálogo que aparece ao abandonar. */
    private static final By CONFIRM_ABANDON = By.cssSelector(".btn-danger");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object sobre um navegador já aberto.
     *
     * @param driver o navegador usado nos testes
     */
    public UserStory6(WebDriver driver) {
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
     * Clica no botão de abandonar a partida.
     */
    public void abandonGame() {
        click(ABANDON_BUTTON);
        pause();
    }

    /**
     * Indica se o diálogo de confirmação do abandono está visível.
     *
     * @return true se o botão de confirmar estiver visível
     */
    public boolean isAbandonConfirmationShown() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(CONFIRM_ABANDON)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Confirma o abandono da partida no diálogo.
     */
    public void confirmAbandon() {
        click(CONFIRM_ABANDON);
        pause();
    }

    /**
     * Indica se o jogo voltou ao ecrã inicial, onde o botão "Play vs robot" está de novo visível.
     *
     * @return true se o botão "Play vs robot" estiver visível
     */
    public boolean isBackAtHome() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(PLAY_VS_ROBOT)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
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