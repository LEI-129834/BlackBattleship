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
 * Page Object correspondente ao cenário {@code UserStoryTest11} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Encapsula a abertura da página principal do Battleship em PaperGames.io, o acesso ao modal
 * de Definições, a desativação do Som, a ativação do Dark Mode e o encerramento do modal no botão "X".
 */
public class UserStory11 {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);
    private static final Duration COOKIE_TIMEOUT = Duration.ofSeconds(5);
    private static final Duration ACTION_VERIFY_TIMEOUT = Duration.ofSeconds(3);
    private static final long USER_PACE_MS = 1000L;

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By settingsButton = By.cssSelector("app-settings-menu button");
    private final By settingsDialog = By.cssSelector("app-settings-dialog");
    private final By soundToggleButton = By.cssSelector("#settings-sound-button");
    private final By darkModeToggleButton = By.cssSelector("#settings-dark-mode-button");
    private final By closeSettingsButton = By.xpath("//app-settings-dialog//header//button");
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
     * Constrói o Page Object para a User Story 11.
     *
     * @param driver instância ativa do {@link WebDriver} utilizada para controlar o navegador
     */
    public UserStory11(WebDriver driver) {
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
        waitForVisibleClickable(settingsButton);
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
     * Abre o modal de Definições clicando no ícone da roda dentada no cabeçalho.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Clique na Roda das Definições".
     */
    public void openSettings() {
        dismissOverlaysIfPresent();
        safeClick(settingsButton);
        if (!waitForVisibility(settingsDialog, ACTION_VERIFY_TIMEOUT)) {
            dismissOverlaysIfPresent();
            safeClick(settingsButton);
            wait.until(ExpectedConditions.visibilityOfElementLocated(settingsDialog));
        }
        waitForVisibleClickable(soundToggleButton);
        pause(USER_PACE_MS);
    }

    /**
     * Alterna o interruptor de Som nas definições (desligando o som quando está ativo por omissão).
     * <p>
     * Passo registado no ficheiro {@code .side}: "Desliguei o Som".
     */
    public void toggleSound() {
        boolean before = isSoundEnabled();
        safeClick(soundToggleButton);
        if (!waitForToggleStateChange(soundToggleButton, before)) {
            safeClick(soundToggleButton);
            waitForToggleStateChange(soundToggleButton, before);
        }
        pause(USER_PACE_MS);
    }

    /**
     * Alterna o interruptor de Dark Mode nas definições (ativando o modo escuro quando está desativo por omissão).
     * <p>
     * Passo registado no ficheiro {@code .side}: "Clique no Dark Mode".
     */
    public void toggleDarkMode() {
        boolean before = isDarkModeEnabled();
        safeClick(darkModeToggleButton);
        if (!waitForToggleStateChange(darkModeToggleButton, before)) {
            safeClick(darkModeToggleButton);
            waitForToggleStateChange(darkModeToggleButton, before);
        }
        pause(USER_PACE_MS);
    }

    /**
     * Fecha o modal de Definições clicando no botão "X" no cabeçalho do diálogo.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Clique no \"X\" para sair das Definições".
     */
    public void closeSettings() {
        safeClick(closeSettingsButton);
        if (!waitForInvisibility(settingsDialog, ACTION_VERIFY_TIMEOUT)) {
            if (isSettingsDialogOpen()) {
                safeClick(closeSettingsButton);
            }
            wait.until(ExpectedConditions.invisibilityOfElementLocated(settingsDialog));
        }
        pause(USER_PACE_MS);
    }

    /**
     * Verifica se o modal de Definições está atualmente aberto e visível.
     *
     * @return {@code true} se o diálogo de definições estiver visível; {@code false} caso contrário
     */
    public boolean isSettingsDialogOpen() {
        for (WebElement dialog : driver.findElements(settingsDialog)) {
            try {
                if (dialog.isDisplayed()) {
                    return true;
                }
            } catch (StaleElementReferenceException ignored) {
                // Elemento removido durante animação de fecho.
            }
        }
        return false;
    }

    /**
     * Verifica se o modal de Definições está fechado (invisível ou removido do DOM).
     *
     * @return {@code true} se o diálogo de definições não estiver visível; {@code false} caso contrário
     */
    public boolean isSettingsDialogClosed() {
        try {
            return wait.ignoring(StaleElementReferenceException.class)
                    .until(ExpectedConditions.invisibilityOfElementLocated(settingsDialog));
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Indica o estado atual do interruptor de Som através do atributo {@code aria-checked}.
     *
     * @return {@code true} se o som estiver ativado; {@code false} caso contrário
     */
    public boolean isSoundEnabled() {
        return readToggleState(soundToggleButton);
    }

    /**
     * Indica o estado atual do interruptor de Dark Mode através do atributo {@code aria-checked}.
     *
     * @return {@code true} se o Dark Mode estiver ativado; {@code false} caso contrário
     */
    public boolean isDarkModeEnabled() {
        return readToggleState(darkModeToggleButton);
    }

    /**
     * Obtém o URL atual do navegador.
     *
     * @return string com o URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    private boolean readToggleState(By toggleLocator) {
        String ariaChecked = wait.ignoring(StaleElementReferenceException.class).until(d -> {
            WebElement toggle = findFirstVisible(toggleLocator);
            if (toggle == null) {
                return null;
            }
            String value = toggle.getAttribute("aria-checked");
            return value != null ? value : "false";
        });
        return "true".equalsIgnoreCase(ariaChecked);
    }

    private boolean waitForToggleStateChange(By toggleLocator, boolean initialState) {
        try {
            return new WebDriverWait(driver, ACTION_VERIFY_TIMEOUT)
                    .ignoring(StaleElementReferenceException.class)
                    .until(d -> {
                        WebElement toggle = findFirstVisible(toggleLocator);
                        if (toggle == null) {
                            return false;
                        }
                        boolean currentState = "true".equalsIgnoreCase(toggle.getAttribute("aria-checked"));
                        return currentState != initialState;
                    });
        } catch (TimeoutException e) {
            return false;
        }
    }

    private boolean waitForVisibility(By locator, Duration timeout) {
        try {
            new WebDriverWait(driver, timeout)
                    .ignoring(StaleElementReferenceException.class)
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    private boolean waitForInvisibility(By locator, Duration timeout) {
        try {
            return new WebDriverWait(driver, timeout)
                    .ignoring(StaleElementReferenceException.class)
                    .until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            return false;
        }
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

    private WebElement findFirstVisible(By locator) {
        for (WebElement element : driver.findElements(locator)) {
            try {
                if (element.isDisplayed()) {
                    return element;
                }
            } catch (StaleElementReferenceException ignored) {
                // Ignora elemento obsoleto.
            }
        }
        return null;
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

