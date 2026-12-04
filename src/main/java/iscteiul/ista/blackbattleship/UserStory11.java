package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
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
    private static final Duration COOKIE_TIMEOUT = Duration.ofSeconds(3);
    private static final long USER_PACE_MS = 1200L;

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By settingsButton = By.cssSelector("app-settings-menu button");
    private final By settingsDialog = By.cssSelector("app-settings-dialog");
    private final By soundToggleButton = By.cssSelector("#settings-sound-button");
    private final By darkModeToggleButton = By.cssSelector("#settings-dark-mode-button");
    private final By closeSettingsButton = By.xpath("//app-settings-dialog//header//button");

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
        dismissCookieBannerIfPresent();
        wait.until(ExpectedConditions.elementToBeClickable(settingsButton));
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
     * Abre o modal de Definições clicando no ícone da roda dentada no cabeçalho.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Clique na Roda das Definições".
     */
    public void openSettings() {
        wait.until(ExpectedConditions.elementToBeClickable(settingsButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(settingsDialog));
        pause(USER_PACE_MS);
    }

    /**
     * Alterna o interruptor de Som nas definições (desligando o som quando está ativo por omissão).
     * <p>
     * Passo registado no ficheiro {@code .side}: "Desliguei o Som".
     */
    public void toggleSound() {
        wait.until(ExpectedConditions.elementToBeClickable(soundToggleButton)).click();
        pause(USER_PACE_MS);
    }

    /**
     * Alterna o interruptor de Dark Mode nas definições (ativando o modo escuro quando está desativo por omissão).
     * <p>
     * Passo registado no ficheiro {@code .side}: "Clique no Dark Mode".
     */
    public void toggleDarkMode() {
        wait.until(ExpectedConditions.elementToBeClickable(darkModeToggleButton)).click();
        pause(USER_PACE_MS);
    }

    /**
     * Fecha o modal de Definições clicando no botão "X" no cabeçalho do diálogo.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Clique no \"X\" para sair das Definições".
     */
    public void closeSettings() {
        wait.until(ExpectedConditions.elementToBeClickable(closeSettingsButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(settingsDialog));
        pause(USER_PACE_MS);
    }

    /**
     * Verifica se o modal de Definições está atualmente aberto e visível.
     *
     * @return {@code true} se o diálogo de definições estiver visível; {@code false} caso contrário
     */
    public boolean isSettingsDialogOpen() {
        List<WebElement> dialogs = driver.findElements(settingsDialog);
        return !dialogs.isEmpty() && dialogs.get(0).isDisplayed();
    }

    /**
     * Verifica se o modal de Definições está fechado (invisível ou removido do DOM).
     *
     * @return {@code true} se o diálogo de definições não estiver visível; {@code false} caso contrário
     */
    public boolean isSettingsDialogClosed() {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(settingsDialog));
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
        WebElement toggle = wait.until(ExpectedConditions.visibilityOfElementLocated(soundToggleButton));
        return "true".equalsIgnoreCase(toggle.getAttribute("aria-checked"));
    }

    /**
     * Indica o estado atual do interruptor de Dark Mode através do atributo {@code aria-checked}.
     *
     * @return {@code true} se o Dark Mode estiver ativado; {@code false} caso contrário
     */
    public boolean isDarkModeEnabled() {
        WebElement toggle = wait.until(ExpectedConditions.visibilityOfElementLocated(darkModeToggleButton));
        return "true".equalsIgnoreCase(toggle.getAttribute("aria-checked"));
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
