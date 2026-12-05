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
 * Page Object correspondente ao cenário {@code UserStoryTest12} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Encapsula a abertura da página principal do Battleship em PaperGames.io, o clique na opção "Home"
 * para aceder ao menu de jogos e a abertura do jogo "Tic Tac Toe".
 */
public class UserStory12 {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String HOME_URL = "https://papergames.io/en/";
    private static final String TIC_TAC_TOE_PATH = "tic-tac-toe";
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);
    private static final Duration COOKIE_TIMEOUT = Duration.ofSeconds(5);
    private static final Duration NAVIGATION_RETRY_TIMEOUT = Duration.ofSeconds(4);
    private static final long USER_PACE_MS = 1000L;

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By homeLink = By.linkText("Home");
    private final By ticTacToeGameLink = By.xpath("//a[.//img[@alt='Tic Tac Toe']]");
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
        waitForDocumentReady();
        dismissCookieBannerIfPresent();
        waitForVisibleClickable(homeLink);
        pause(USER_PACE_MS);
    }

    /**
     * Fecha defensivamente banners de cookies ou consentimento caso surjam ao abrir a página.
     * O método não é bloqueante e prossegue normalmente caso não exista nenhum banner.
     */
    public void dismissCookieBannerIfPresent() {
        dismissCookieBanner(COOKIE_TIMEOUT);
    }

    /**
     * Clica na ligação "Home" do menu lateral para abrir o menu de jogos.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Clique na opção \"Home\" -> Menu de Jogos".
     */
    public void clickHome() {
        dismissOverlaysIfPresent();
        safeClick(homeLink);
        if (!waitForVisibility(ticTacToeGameLink, NAVIGATION_RETRY_TIMEOUT)) {
            handleGoogleVignetteIfPresent(HOME_URL);
            dismissOverlaysIfPresent();
            if (!isElementVisibleNow(ticTacToeGameLink) && isElementVisibleNow(homeLink)) {
                safeClick(homeLink);
            }
            waitForVisibleClickable(ticTacToeGameLink);
        }
        pause(USER_PACE_MS);
    }

    /**
     * Clica no cartão do jogo "Tic Tac Toe" no menu de jogos.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Clique no Jogo TicTacToe".
     */
    public void clickTicTacToe() {
        dismissOverlaysIfPresent();
        safeClick(ticTacToeGameLink);
        if (!waitForUrlContains(TIC_TAC_TOE_PATH, NAVIGATION_RETRY_TIMEOUT)) {
            handleGoogleVignetteIfPresent(HOME_URL);
            dismissOverlaysIfPresent();
            if (!isOnTicTacToePage() && isElementVisibleNow(ticTacToeGameLink)) {
                safeClick(ticTacToeGameLink);
            }
            wait.until(ExpectedConditions.urlContains(TIC_TAC_TOE_PATH));
        }
        pause(USER_PACE_MS);
    }

    /**
     * Verifica se o cartão do jogo "Tic Tac Toe" está visível no menu de jogos.
     *
     * @return {@code true} se o cartão estiver visível; {@code false} caso contrário
     */
    public boolean isTicTacToeGameVisible() {
        try {
            return waitForVisibleClickable(ticTacToeGameLink).isDisplayed();
        } catch (TimeoutException | StaleElementReferenceException e) {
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

    private void handleGoogleVignetteIfPresent(String fallbackUrl) {
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl == null || !currentUrl.contains("#google_vignette")) {
            return;
        }
        try {
            List<WebElement> iframes = driver.findElements(By.cssSelector("iframe[id^='google_ads_iframe'], iframe[name^='aswift_']"));
            for (WebElement iframe : iframes) {
                try {
                    driver.switchTo().frame(iframe);
                    List<WebElement> dismissButtons = driver.findElements(
                            By.cssSelector("#dismiss-button, div[aria-label='Close ad'], button[aria-label='Close ad']"));
                    for (WebElement btn : dismissButtons) {
                        if (btn.isDisplayed()) {
                            btn.click();
                            driver.switchTo().defaultContent();
                            pause(500L);
                            return;
                        }
                    }
                    // Verifica também iframes aninhados do anúncio Google Vignette
                    for (WebElement innerFrame : driver.findElements(By.tagName("iframe"))) {
                        try {
                            driver.switchTo().frame(innerFrame);
                            List<WebElement> innerDismiss = driver.findElements(
                                    By.cssSelector("#dismiss-button, div[aria-label='Close ad'], button[aria-label='Close ad']"));
                            for (WebElement btn : innerDismiss) {
                                if (btn.isDisplayed()) {
                                    btn.click();
                                    driver.switchTo().defaultContent();
                                    pause(500L);
                                    return;
                                }
                            }
                            driver.switchTo().parentFrame();
                        } catch (Exception ignored) {
                            driver.switchTo().parentFrame();
                        }
                    }
                } catch (Exception ignored) {
                    // Tenta próximo iframe.
                } finally {
                    driver.switchTo().defaultContent();
                }
            }
        } catch (Exception ignored) {
            driver.switchTo().defaultContent();
        }
        // Fallback: limpa o fragmento #google_vignette regressando à página anterior de catálogo
        if (driver.getCurrentUrl() != null && driver.getCurrentUrl().contains("#google_vignette")) {
            driver.get(fallbackUrl);
            waitForDocumentReady();
        }
    }

    private boolean waitForVisibility(By locator, Duration timeout) {
        try {
            new WebDriverWait(driver, timeout)
                    .ignoring(StaleElementReferenceException.class)
                    .until(d -> isElementVisibleNow(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    private boolean waitForUrlContains(String fragment, Duration timeout) {
        try {
            return new WebDriverWait(driver, timeout)
                    .until(ExpectedConditions.urlContains(fragment));
        } catch (TimeoutException e) {
            return false;
        }
    }

    private boolean isElementVisibleNow(By locator) {
        for (WebElement element : driver.findElements(locator)) {
            try {
                if (element.isDisplayed()) {
                    return true;
                }
            } catch (StaleElementReferenceException ignored) {
                // Elemento atualizado durante a navegação.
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

