package selenium129843;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário UserStoryTest2 (Jogar com um Amigo / Modo Online).
 * Encapsula os localizadores e as interações com os elementos da página web do jogo Batalha Naval.
 */
public class UserStory2 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** URL base da aplicação web de Batalha Naval. */
    private static final String PAGE_URL = "https://papergames.io/en/battleship";

    /** Localizador CSS do botão para selecionar o modo de jogo online / amigo na página inicial. */
    private final By playOnlineButton = By.cssSelector(".w-100:nth-child(1) > .btn-lg > .front");

    /**
     * Construtor da Page Object Class selenium129843.UserStory2.
     *
     * @param driver Instância ativa do Selenium WebDriver.
     */
    public UserStory2(WebDriver driver) {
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
     * Aguarda que o botão de modo online/amigo fique clicável e entra nesse modo de jogo.
     */
    public void clickPlayOnline() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playOnlineButton));
        button.click();
    }

    /**
     * Obtém o URL atual do navegador para validar que a navegação avançou.
     *
     * @return O endereço URL atual no browser.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
