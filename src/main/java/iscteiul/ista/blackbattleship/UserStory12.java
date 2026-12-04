package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object correspondente ao cenário {@code UserStoryTest12} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Encapsula a abertura da página principal do Battleship em PaperGames.io, o clique na opção "Home"
 * para aceder ao menu de jogos e a abertura do jogo "Tic Tac Toe".
 */
public class UserStory12 {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String TIC_TAC_TOE_PATH = "tic-tac-toe";
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);
    private static final Duration COOKIE_TIMEOUT = Duration.ofSeconds(3);
    private static final long USER_PACE_MS = 1200L;

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By homeLink = By.linkText("Home");
    private final By ticTacToeGameLink = By.xpath("//a[.//img[@alt='Tic Tac Toe']]");

    private final List<By> cookieConsentLocators = List.of(
            By.cssSelector("button.fc-cta-consent"),
            By.cssSelector("button[aria-label='Consent']"),
            By.cssSelector("#onetrust-accept-btn-handler"),
            By.xpath("//button[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') or "
                    + "contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept all') or "
                    + "contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'aceitar')]")
    );

    /**
     * Constrói o Page Object para a User Story 12.
     *
     * @param driver instância ativa do {@link WebDriver} utilizada para controlar o navegador
     */
    public UserStory12(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
    }

    /**
     * Abre a página principal do Battleship em PaperGames.io.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Abri a página Principal".
     * Fecha defensivamente eventuais banners de cookies/consentimento antes de prosseguir.
     */
    public void openMainPage() {
        driver.get(BASE_URL);
        dismissCookieBannerIfPresent();
        wait.until(ExpectedConditions.elementToBeClickable(homeLink));
        pause(USER_PACE_MS);
    }

    /**
     * Fecha defensivamente banners de cookies ou consentimento caso surjam ao abrir a página.
     * O método não é bloqueante e prossegue normalmente caso não exista nenhum banner.
     */
    public void dismissCookieBannerIfPresent() {
        WebDriverWait shortWait = new WebDriverWait(driver, COOKIE_TIMEOUT);
        try {
            WebElement consentButton = shortWait.until(d -> {
                for (By locator : cookieConsentLocators) {
                    for (WebElement element : d.findElements(locator)) {
                        if (element.isDisplayed() && element.isEnabled()) {
                            return element;
                        }
                    }
                }
                return null;
            });
            if (consentButton != null) {
                consentButton.click();
                pause(500L);
            }
        } catch (Exception ignored) {
            // Nenhum banner de cookies/consentimento visível; prossegue normalmente.
        }
    }

    /**
     * Clica na ligação "Home" do menu lateral para abrir o menu de jogos.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Clique na opção \"Home\" -> Menu de Jogos".
     */
    public void clickHome() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(homeLink));
        scrollIntoView(link);
        link.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(ticTacToeGameLink));
        pause(USER_PACE_MS);
    }

    /**
     * Clica no cartão do jogo "Tic Tac Toe" no menu de jogos.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Clique no Jogo TicTacToe".
     */
    public void clickTicTacToe() {
        WebElement gameCard = wait.until(ExpectedConditions.elementToBeClickable(ticTacToeGameLink));
        scrollIntoView(gameCard);
        gameCard.click();
        wait.until(ExpectedConditions.urlContains(TIC_TAC_TOE_PATH));
        pause(USER_PACE_MS);
    }

    /**
     * Verifica se o cartão do jogo "Tic Tac Toe" está visível no menu de jogos.
     *
     * @return {@code true} se o cartão estiver visível; {@code false} caso contrário
     */
    public boolean isTicTacToeGameVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(ticTacToeGameLink)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Verifica se o navegador navegou com sucesso para a página do jogo "Tic Tac Toe".
     *
     * @return {@code true} se o URL atual contiver {@code tic-tac-toe}; {@code false} caso contrário
     */
    public boolean isOnTicTacToePage() {
        String currentUrl = driver.getCurrentUrl();
        return currentUrl != null && currentUrl.contains(TIC_TAC_TOE_PATH);
    }

    /**
     * Obtém o URL atual do navegador.
     *
     * @return string com o URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Obtém o título atual da página no navegador.
     *
     * @return string com o título da página
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Garante que o elemento alvo está visível na viewport antes de interagir.
     *
     * @param element elemento Web a posicionar na área visível
     */
    private void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    /**
     * Executa uma pausa controlada para simular o ritmo de interação de um utilizador real.
     *
     * @param millis duração da pausa em milissegundos
     */
    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
