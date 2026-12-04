package selenium129830;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário UserStory15 (Ver Loja e Planos / Shop & Pricing).
 * Encapsula os localizadores e as interações de navegação para as páginas Shop e Pricing.
 */
public class UserStory15 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private final By shopLink = By.cssSelector("a[href*='/en/shop']");
    private final By pricingLink = By.cssSelector("a[href*='/en/pricing/gruppo']");

    /**
     * Construtor da classe Page Object UserStory15.
     *
     * @param driver Instância do WebDriver utilizada para controlar o navegador.
     */
    public UserStory15(WebDriver driver) {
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
     * Fecha ou remove do DOM o modal de consentimento de cookies (fc-consent-root) caso bloqueie a página.
     */
    public void dismissOverlays() {
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll('.fc-consent-root, .fc-dialog-overlay').forEach(el => el.remove());"
        );
    }

    /**
     * Clica na opção "Shop" no menu de navegação e aguarda o carregamento do URL.
     */
    public void clickShop() {
        dismissOverlays();
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(shopLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        wait.until(ExpectedConditions.urlContains("/en/shop"));
    }

    /**
     * Clica na opção "Pricing" no menu de navegação e aguarda o carregamento do URL.
     */
    public void clickPricing() {
        dismissOverlays();
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(pricingLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        wait.until(ExpectedConditions.urlContains("/en/pricing/gruppo"));
    }

    /**
     * Obtém o URL atual da página após a navegação.
     *
     * @return O endereço URL atual no navegador.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}