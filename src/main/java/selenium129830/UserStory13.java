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
 * Page Object Class correspondente ao cenário UserStory13 (Ver Ranking Diário).
 * Encapsula os localizadores e as interações na página web do jogo Battleship.
 */
public class UserStory13 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL = "https://papergames.io/en/battleship";
    private final By seeAllButton = By.cssSelector(".text-end > .btn");

    /**
     * Construtor da classe Page Object UserStory1.
     *
     * @param driver Instância do WebDriver utilizada para controlar o navegador.
     */
    public UserStory13(WebDriver driver) {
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
     * Clica no botão "See all" para expandir o ranking diário e aguarda a atualização do URL.
     */
    public void clickSeeAllDailyLeaderboard() {
        dismissOverlays();
        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(seeAllButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();", button);
        wait.until(ExpectedConditions.urlContains("/en/t/"));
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