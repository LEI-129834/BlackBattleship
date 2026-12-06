package selenium129834;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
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
    private static final Duration COOKIE_TIMEOUT = Duration.ofSeconds(5);
    private static final Duration NAVIGATION_RETRY_TIMEOUT = Duration.ofSeconds(4);
    private static final long USER_PACE_MS = 1000L;

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By myTournamentsLink = By.cssSelector("a[href*='/en/t/my-tournaments']");
    private final By battleshipActionButtons = By.cssSelector("app-juicy-button");
    private final By myTournamentsHeading = By.xpath("//h1[contains(normalize-space(.), 'My tournaments')]");
    private final By unauthenticatedNotice = By.xpath("//*[contains(normalize-space(.), 'You are not authenticated')]");
    private final By cookieOverlay = By.cssSelector(".fc-dialog-overlay, .fc-consent-root");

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
        waitForDocumentReady();
        dismissCookieBannerIfPresent();
        waitForVisibleClickable(myTournamentsLink);
        pause(USER_PACE_MS);
    }

    /**
     * Fecha defensivamente banners de cookies ou consentimento caso surjam ao abrir a página.
     * O método não é bloqueante e ignora a ausência do banner.
     */
    public void dismissCookieBannerIfPresent() {
        dismissCookieBanner(COOKIE_TIMEOUT);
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
        dismissOverlaysIfPresent();
        safeClick(myTournamentsLink);
        if (!waitForMyTournamentsSection(NAVIGATION_RETRY_TIMEOUT)) {
            dismissOverlaysIfPresent();
            if (!isMyTournamentsSectionLoaded()) {
                safeClick(myTournamentsLink);
            }
            wait.ignoring(StaleElementReferenceException.class).until(d -> isMyTournamentsSectionLoaded());
        }
        pause(USER_PACE_MS);
    }

    /**
     * Verifica se a ligação "My tournaments" está visível na navegação.
     *
     * @return {@code true} se a ligação estiver visível; {@code false} caso contrário
     */
    public boolean isMyTournamentsLinkVisible() {
        try {
            return waitForVisibleClickable(myTournamentsLink).isDisplayed();
        } catch (TimeoutException | StaleElementReferenceException e) {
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
        return anyDisplayed(battleshipActionButtons);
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
        boolean headingVisible = anyDisplayed(myTournamentsHeading);
        boolean authNoticeVisible = anyDisplayed(unauthenticatedNotice);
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

    private boolean waitForMyTournamentsSection(Duration timeout) {
        try {
            return new WebDriverWait(driver, timeout)
                    .ignoring(StaleElementReferenceException.class)
                    .until(d -> isMyTournamentsSectionLoaded());
        } catch (TimeoutException e) {
            return false;
        }
    }

    private boolean anyDisplayed(By locator) {
        for (WebElement element : driver.findElements(locator)) {
            try {
                if (element.isDisplayed()) {
                    return true;
                }
            } catch (StaleElementReferenceException ignored) {
                // Elemento atualizado durante a transição Angular.
            }
        }
        return false;
    }

    private void waitForDocumentReady() {
        try {
            wait.until(d -> "complete".equals(((JavascriptExecutor) d).executeScript("return document.readyState")));
        } catch (Exception ignored) {
            // Prossegue com as esperas explícitas.
        }
    }

    private void dismissCookieBanner(Duration timeout) {
        WebDriverWait shortWait = new WebDriverWait(driver, timeout);
        try {
            WebElement consentButton = shortWait.ignoring(StaleElementReferenceException.class).until(d -> {
                for (By locator : cookieConsentLocators) {
                    for (WebElement element : d.findElements(locator)) {
                        try {
                            if (element.isDisplayed() && element.isEnabled()) {
                                return element;
                            }
                        } catch (StaleElementReferenceException ignored) {
                            // Continua à procura.
                        }
                    }
                }
                return null;
            });
            if (consentButton != null) {
                try {
                    consentButton.click();
                } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", consentButton);
                }
                waitOverlayDisappear();
            }
        } catch (Exception ignored) {
            // Nenhum banner de cookies/consentimento visível; prossegue normalmente.
        }
    }

    private void dismissOverlaysIfPresent() {
        dismissCookieBanner(Duration.ofMillis(400));
        waitOverlayDisappear();
    }

    private void waitOverlayDisappear() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .ignoring(StaleElementReferenceException.class)
                    .until(ExpectedConditions.invisibilityOfElementLocated(cookieOverlay));
        } catch (Exception ignored) {
            // Sem overlay ativo ou já removido.
        }
    }

    private WebElement waitForVisibleClickable(By locator) {
        return wait.ignoring(StaleElementReferenceException.class).until(d -> {
            for (WebElement element : d.findElements(locator)) {
                try {
                    if (element.isDisplayed() && element.isEnabled()) {
                        return element;
                    }
                } catch (StaleElementReferenceException ignored) {
                    // Continua a aguardar elemento estável.
                }
            }
            return null;
        });
    }

    private void safeClick(By locator) {
        RuntimeException lastException = null;
        for (int attempt = 1; attempt <= 4; attempt++) {
            try {
                WebElement element = waitForVisibleClickable(locator);
                scrollIntoView(element);
                pause(200L);
                element.click();
                return;
            } catch (ElementClickInterceptedException e) {
                lastException = e;
                dismissOverlaysIfPresent();
                if (attempt == 4) {
                    WebElement element = waitForVisibleClickable(locator);
                    scrollIntoView(element);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                    return;
                }
                pause(350L);
            } catch (StaleElementReferenceException e) {
                lastException = e;
                pause(250L);
            }
        }
        if (lastException != null) {
            throw lastException;
        }
    }

    /**
     * Garante que o elemento alvo está visível na viewport antes de interagir.
     *
     * @param element elemento Web a posicionar na área visível
     */
    private void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'center'});", element);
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

