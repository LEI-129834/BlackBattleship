package selenium129850;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da user story 7: "Ler Regras e Estratégias".
 * <p>
 * Na página inicial do jogo (<a href="https://papergames.io/en/battleship">papergames.io/en/battleship</a>)
 * as regras e as estratégias são texto da própria página, por isso esta classe só tem de
 * deslocar a página até cada secção e devolver o que lá aparece.
 * <p>
 * A classe contém apenas operações sobre a página (localizadores CSS e XPath); as asserções
 * ficam na Page Test Class {@link UserStory7Test}.
 */
public class UserStory7 {

    /** Endereço da página inicial do jogo, em inglês. */
    public static final String URL = "https://papergames.io/en/battleship";

    private static final Duration TIMEOUT = Duration.ofSeconds(10);
    private static final long PAUSE_MS = 700;

    private static final By PAGE_TITLE = By.cssSelector("h1");
    private static final By RULES_HEADING =
            By.xpath("//h2[normalize-space()='Rules of Battleship game online']");
    private static final By GIFTS_HEADING = By.xpath("//h3[normalize-space()='Gifts']");
    private static final By WEAPONS_HEADING = By.xpath("//h3[normalize-space()='Weapons']");
    private static final By STRATEGY_HEADING =
            By.xpath("//h2[normalize-space()='Battleships strategy: tactics to win']");
    private static final By TARGETING_HEADING =
            By.xpath("//h3[normalize-space()='Targeting effectively']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object sobre um navegador já aberto.
     *
     * @param driver o navegador usado nos testes
     */
    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
    }

    /**
     * Abre a página inicial do jogo e espera que o título fique visível.
     */
    public void open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(PAGE_TITLE));
        pause();
    }

    /**
     * Devolve o título principal da página.
     *
     * @return o texto do título (por exemplo, "Battleship Online")
     */
    public String getPageTitle() {
        return driver.findElement(PAGE_TITLE).getText();
    }

    /**
     * Desloca a página até à secção das regras do jogo.
     */
    public void scrollToRules() {
        scrollTo(RULES_HEADING);
    }

    /**
     * Devolve o título da secção das regras.
     *
     * @return o texto do título da secção
     */
    public String getRulesHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(RULES_HEADING)).getText();
    }

    /**
     * Indica se a subsecção dos presentes (Gifts) existe dentro das regras.
     *
     * @return true se existir
     */
    public boolean hasGiftsSection() {
        return !driver.findElements(GIFTS_HEADING).isEmpty();
    }

    /**
     * Indica se a subsecção das armas (Weapons) existe dentro das regras.
     *
     * @return true se existir
     */
    public boolean hasWeaponsSection() {
        return !driver.findElements(WEAPONS_HEADING).isEmpty();
    }

    /**
     * Desloca a página até à secção das estratégias.
     */
    public void scrollToStrategies() {
        scrollTo(STRATEGY_HEADING);
    }

    /**
     * Devolve o título da secção das estratégias.
     *
     * @return o texto do título da secção
     */
    public String getStrategyHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(STRATEGY_HEADING)).getText();
    }

    /**
     * Indica se a subsecção "Targeting effectively" existe dentro das estratégias.
     *
     * @return true se existir
     */
    public boolean hasTargetingSection() {
        return !driver.findElements(TARGETING_HEADING).isEmpty();
    }

    // ------------------------------------------------------------------

    private void scrollTo(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        wait.until(ExpectedConditions.visibilityOf(element));
        pause();
    }

    /** Pausa curta, para a execução se parecer com a de uma pessoa a ler a página. */
    private void pause() {
        try {
            Thread.sleep(PAUSE_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}