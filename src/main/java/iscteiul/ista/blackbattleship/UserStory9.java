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
 * Page Object correspondente ao cenário {@code UserStoryTest9} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Encapsula a abertura da página principal do jogo Battleship na plataforma PaperGames.io
 * e a interação com o botão "Play vs Robot", bem como métodos de verificação de estado.
 */
public class UserStory9 {

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);
    private static final Duration COOKIE_TIMEOUT = Duration.ofSeconds(3);
    private static final long USER_PACE_MS = 1200L;

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playVsRobotButton = By.xpath("//app-juicy-button[2]/button");
    private final By modalOrGameContainer = By.cssSelector("mat-dialog-container, app-game, app-room, app-battleship-game");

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
        dismissCookieBannerIfPresent();
        wait.until(ExpectedConditions.visibilityOfElementLocated(playVsRobotButton));
        pause(USER_PACE_MS);
    }

    /**
     * Fecha defensivamente banners de cookies ou consentimento caso surjam ao abrir a página.
     * O método não é bloqueante: se nenhum banner estiver presente dentro de um curto intervalo,
     * a execução prossegue normalmente sem lançar exceções.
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
     * Clica no botão "Play vs Robot" na página principal.
     * <p>
     * Passo registado no ficheiro {@code .side}: "Carreguei em Play vs Robot".
     */
    public void clickPlayVsRobot() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        scrollIntoView(button);
        button.click();
        pause(USER_PACE_MS);
    }

    /**
     * Verifica se o botão "Play vs Robot" está visível na página principal.
     *
     * @return {@code true} se o botão estiver visível; {@code false} caso contrário
     */
    public boolean isPlayVsRobotButtonVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(playVsRobotButton)).isDisplayed();
        } catch (TimeoutException e) {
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
        try {
            return wait.until(d -> {
                String currentUrl = d.getCurrentUrl();
                if (currentUrl != null && !currentUrl.equals(BASE_URL) && !currentUrl.equals(BASE_URL + "/")) {
                    return true;
                }
                List<WebElement> elements = d.findElements(modalOrGameContainer);
                return elements.stream().anyMatch(WebElement::isDisplayed);
            });
        } catch (TimeoutException e) {
            return false;
        }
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
