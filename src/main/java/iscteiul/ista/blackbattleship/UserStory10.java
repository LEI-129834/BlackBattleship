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
 * Page Object correspondente ao cenário {@code UserStoryTest10} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Encapsula a abertura da página principal do Battleship em PaperGames.io e a navegação
 * para a secção "My tournaments", bem como os respetivos métodos de verificação de estado.
 */
public class UserStory10 {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String MY_TOURNAMENTS_PATH = "/en/t/my-tournaments";
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);
    private static final Duration COOKIE_TIMEOUT = Duration.ofSeconds(3);
    private static final long USER_PACE_MS = 1200L;

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By myTournamentsLink = By.cssSelector("a[href*='/en/t/my-tournaments']");
    private final By battleshipActionButtons = By.cssSelector("app-juicy-button");
    private final By myTournamentsHeading = By.xpath("//h1[contains(normalize-space(.), 'My tournaments')]");
    private final By unauthenticatedNotice = By.xpath("//*[contains(normalize-space(.), 'You are not authenticated')]");

    private final List<By> cookieConsentLocators = List.of(
            By.cssSelector("button.fc-cta-consent"),
            By.cssSelector("button[aria-label='Consent']"),
            By.cssSelector("#onetrust-accept-btn-handler"),
            By.xpath("//button[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent') or "
                    + "contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept all') or "
                    + "contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'aceitar')]")
    );

    /**
     * Constrói o Page Object para a User Story 10.
     *
     * @param driver instância ativa do {@link WebDriver} utilizada para controlar o navegador
     */
    public UserStory10(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
    }

    /**
     * Abre a página principal do Battleship em PaperGames.io.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Abri a página principal".
     * Fecha defensivamente eventuais banners de cookies/consentimento antes de prosseguir.
     */
    public void openMainPage() {
        driver.get(BASE_URL);
        dismissCookieBannerIfPresent();
        wait.until(ExpectedConditions.visibilityOfElementLocated(myTournamentsLink));
        pause(USER_PACE_MS);
    }

    /**
     * Fecha defensivamente banners de cookies ou consentimento caso surjam ao abrir a página.
     * O método não é bloqueante e ignora a ausência do banner.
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
     * Clica na ligação "My tournaments" do menu lateral de navegação.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Clique em \"My Tournments\"".
     * Aguarda pela transição da vista, quer seja o carregamento direto da página
     * {@code /en/t/my-tournaments} (utilizador autenticado) quer seja o aviso de autenticação
     * apresentado pela plataforma para utilizadores convidados.
     */
    public void clickMyTournaments() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(myTournamentsLink));
        scrollIntoView(link);
        link.click();
        wait.until(d -> isMyTournamentsSectionLoaded());
        pause(USER_PACE_MS);
    }

    /**
     * Verifica se a ligação "My tournaments" está visível na navegação.
     *
     * @return {@code true} se a ligação estiver visível; {@code false} caso contrário
     */
    public boolean isMyTournamentsLinkVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(myTournamentsLink)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Verifica se o ecrã principal de jogo (lobby do Battleship com botões de iniciar partida)
     * está atualmente visível.
     *
     * @return {@code true} se os botões principais do lobby do Battleship estiverem visíveis
     */
    public boolean isBattleshipLobbyVisible() {
        return driver.findElements(battleshipActionButtons).stream().anyMatch(WebElement::isDisplayed);
    }

    /**
     * Verifica se a secção "My tournaments" foi aberta com sucesso, aceitando tanto a página
     * autenticada ({@code /en/t/my-tournaments} ou cabeçalho "My tournaments") como a vista de
     * acesso restrito ("You are not authenticated") apresentada a utilizadores não autenticados.
     *
     * @return {@code true} se a navegação para a secção "My tournaments" tiver ocorrido
     */
    public boolean isMyTournamentsSectionLoaded() {
        String currentUrl = driver.getCurrentUrl();
        boolean urlMatches = currentUrl != null && currentUrl.contains(MY_TOURNAMENTS_PATH);
        boolean headingVisible = driver.findElements(myTournamentsHeading).stream().anyMatch(WebElement::isDisplayed);
        boolean authNoticeVisible = driver.findElements(unauthenticatedNotice).stream().anyMatch(WebElement::isDisplayed);
        return urlMatches || headingVisible || authNoticeVisible;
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
