package selenium129830;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação em JUnit para o cenário UserStory15.
 * Utiliza a classe Page Object {@link UserStory15} para testar o acesso às páginas Shop e Pricing.
 */
public class UserStory15Test {

    private WebDriver driver;
    private UserStory15 userStory15Page;

    /**
     * Inicializa o WebDriver do Chrome e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory15Page = new UserStory15(driver);
    }

    /**
     * Testa a navegação sequencial para as páginas "Shop" e "Pricing"
     * e valida os respetivos endereços URL.
     *
     * @throws InterruptedException Caso a pausa de visualização seja interrompida.
     */
    @Test
    public void testUserStory3() throws InterruptedException {
        // Aceder à página inicial do jogo e definir dimensão da janela
        userStory15Page.openPage();
        Thread.sleep(1500);

        // Clicar em Shop e validar navegação
        userStory15Page.clickShop();
        Thread.sleep(1500);
        assertTrue(userStory15Page.getCurrentUrl().contains("/en/shop"),
                "O URL deveria conter '/en/shop' após clicar em 'Shop'.");

        // Clicar em Pricing e validar navegação
        userStory15Page.clickPricing();
        Thread.sleep(2000);
        assertTrue(userStory15Page.getCurrentUrl().contains("/en/pricing/gruppo"),
                "O URL deveria conter '/en/pricing/gruppo' após clicar em 'Pricing'.");
    }

    /**
     * Fecha a janela e encerra a sessão do WebDriver após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
