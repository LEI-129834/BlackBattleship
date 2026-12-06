package selenium129830;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

/**
 * Page Object Class correspondente ao cenário UserStory16 (Aceder a API, Changelog e Developers).
 * Encapsula os localizadores, interações de navegação e gestão de separadores/janelas.
 */
public class UserStory16 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private final By apiLink = By.cssSelector("a[href*='/en/pricing/games-as-a-service']");
    private final By changelogLink = By.cssSelector("a[href*='/en/changelog']");
    private final By developersLink = By.cssSelector("a[href*='developers.papergames.io']");

    /**
     * Construtor da classe Page Object UserStory16.
     *
     * @param driver Instância do WebDriver utilizada para controlar o navegador.
     */
    public UserStory16(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Acede à página inicial do jogo Battleship e inicializa a dimensão da janela.
     */
    public void openPage() {
        driver.get(BASE_URL);
        driver.manage().window().setSize(new Dimension(1440, 900));
        dismissOverlays();
    }

    /**
     * Remove do DOM qualquer overlay de consentimento de cookies que impeça os cliques.
     */
    public void dismissOverlays() {
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll('.fc-consent-root, .fc-dialog-overlay').forEach(el => el.remove());"
        );
    }

    /**
     * Clica no botão/ligação "API" e aguarda a atualização do URL.
     */
    public void clickApi() {
        dismissOverlays();
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(apiLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();", link);
        wait.until(ExpectedConditions.urlContains("/en/pricing/games-as-a-service"));
    }

    /**
     * Clica no botão/ligação "Changelog" e aguarda a atualização do URL.
     */
    public void clickChangelog() {
        dismissOverlays();
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(changelogLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();", link);
        wait.until(ExpectedConditions.urlContains("/en/changelog"));
    }

    /**
     * Clica na ligação "Developers" (que abre num novo separador/janela) e muda o foco para essa janela.
     *
     * @return O identificador (handle) da janela original para posterior retorno.
     */
    public String clickDevelopersAndSwitchWindow() {
        dismissOverlays();
        String originalWindow = driver.getWindowHandle();
        int initialWindowCount = driver.getWindowHandles().size();

        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(developersLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();", link);

        wait.until(ExpectedConditions.numberOfWindowsToBe(initialWindowCount + 1));
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        return originalWindow;
    }

    /**
     * Fecha a janela atual e regressa à janela principal especificada.
     *
     * @param originalWindowHandle Identificador (handle) da janela principal.
     */
    public void closeCurrentWindowAndReturn(String originalWindowHandle) {
        driver.close();
        driver.switchTo().window(originalWindowHandle);
    }

    /**
     * Obtém o URL atual da janela ativa.
     *
     * @return O endereço URL atual no navegador.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}