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
 * Page Object correspondente ao cenário {@code UserStoryTest9} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Encapsula a abertura da página principal do jogo Battleship na plataforma PaperGames.io
 * e a interação com o botão "Play vs Robot", bem como métodos de verificação de estado.
 */
public class UserStory9 {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);
    private static final Duration COOKIE_TIMEOUT = Duration.ofSeconds(5);
    private static final Duration FLOW_RETRY_TIMEOUT = Duration.ofSeconds(4);
    private static final long USER_PACE_MS = 1000L;

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playVsRobotButton = By.xpath("//app-juicy-button[2]/button");
    private final By modalOrGameContainer = By.cssSelector(
            "mat-dialog-container, [role='dialog'], app-game, app-room, app-battleship-game");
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
     * Constrói o Page Object para a User Story 9.
     *
     * @param driver instância ativa do {@link WebDriver} utilizada para controlar o navegador
     */
    public UserStory9(WebDriver driver) {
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
        waitForVisibleClickable(playVsRobotButton);
        pause(USER_PACE_MS);
    }

    /**
     * Fecha defensivamente banners de cookies ou consentimento caso surjam ao abrir a página.
     * O método não é bloqueante: se nenhum banner estiver presente dentro de um curto intervalo,
     * a execução prossegue normalmente sem lançar exceções.
     */
    public void dismissCookieBannerIfPresent() {
        dismissCookieBanner(COOKIE_TIMEOUT);
    }

    /**
     * Clica no botão "Play vs Robot" na página principal.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Carreguei em Play vs Robot".
     * Caso um overlay tardio ou a hidratação inicial da página absorva o primeiro clique,
     * tenta novamente de forma segura.
     */
    public void clickPlayVsRobot() {
        dismissOverlaysIfPresent();
        safeClick(playVsRobotButton);
        if (!waitForPlayVsRobotFlow(FLOW_RETRY_TIMEOUT)) {
            dismissOverlaysIfPresent();
            if (isElementVisibleNow(playVsRobotButton)) {
                safeClick(playVsRobotButton);
            }
        }
        pause(USER_PACE_MS);
    }

    /**
     * Verifica se o botão "Play vs Robot" está visível na página principal.
     *
     * @return {@code true} se o botão estiver visível; {@code false} caso contrário
     */
    public boolean isPlayVsRobotButtonVisible() {
        try {
            return waitForVisibleClickable(playVsRobotButton).isDisplayed();
        } catch (TimeoutException | StaleElementReferenceException e) {
            return false;
        }
    }

    /**
     * Verifica se o clique em "Play vs Robot" despoletou uma transição de estado,
     * seja pela alteração do URL (entrada numa sala/jogo) ou pela abertura de um diálogo/modal
     * (por exemplo, pedido de nickname para convidado ou janela de jogo).
     *
     * @return {@code true} se o URL mudou relativamente à página inicial ou se surgiu um modal/conteúdo de jogo
     */
    public boolean hasInitiatedPlayVsRobotFlow() {
        return waitForPlayVsRobotFlow(DEFAULT_TIMEOUT);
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

    private boolean waitForPlayVsRobotFlow(Duration timeout) {
        try {
            return new WebDriverWait(driver, timeout)
                    .ignoring(StaleElementReferenceException.class)
                    .until(d -> {
                        String currentUrl = d.getCurrentUrl();
                        if (currentUrl != null
                                && !currentUrl.equals(BASE_URL)
                                && !currentUrl.equals(BASE_URL + "/")
                                && !currentUrl.contains("#google_vignette")) {
                            return true;
                        }
                        for (WebElement element : d.findElements(modalOrGameContainer)) {
                            try {
                                if (element.isDisplayed()) {
                                    return true;
                                }
                            } catch (StaleElementReferenceException ignored) {
                                // Elemento atualizado durante a transição Angular.
                            }
                        }
                        return false;
                    });
        } catch (TimeoutException e) {
            return false;
        }
    }

    private void waitForDocumentReady() {
        try {
            wait.until(d -> "complete".equals(((JavascriptExecutor) d).executeScript("return document.readyState")));
        } catch (Exception ignored) {
            // Prossegue com as esperas explícitas de elementos.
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

    private boolean isElementVisibleNow(By locator) {
        for (WebElement element : driver.findElements(locator)) {
            try {
                if (element.isDisplayed()) {
                    return true;
                }
            } catch (StaleElementReferenceException ignored) {
                // Ignora elemento obsoleto.
            }
        }
        return false;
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

