package selenium129843;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário UserStoryTest1 (Jogar contra o Robot).
 * Encapsula os localizadores e as interações com os elementos da página web do jogo Batalha Naval.
 */
public class UserStory1 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** URL base da aplicação web de Batalha Naval. */
    private static final String PAGE_URL = "https://papergames.io/en/battleship";

    /** Localizador CSS do botão "Play vs Robot" na página inicial. */
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn > .front");

    /**
     * Construtor da Page Object Class selenium129843.UserStory1.
     *
     * @param driver Instância ativa do Selenium WebDriver.
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo Batalha Naval no navegador.
     */
    public void openPage() {
        driver.get(PAGE_URL);
    }

    /**
     * Aguarda que o botão "Play vs Robot" fique visível e clicável e seleciona esse modo de jogo.
     */
    public void clickPlayVsRobot() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        button.click();
    }

    /**
     * Verifica se o título da página após iniciar o modo contra o robot é válido.
     *
     * @return O título atual da página no browser.
     */
    public String getCurrentPageTitle() {
        return driver.getTitle();
    }
}