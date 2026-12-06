package selenium129843;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import selenium129843.UserStory2;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para validar o cenário UserStoryTest2 (Jogar com um Amigo / Modo Online),
 * utilizando o padrão de desenho Page Object Model.
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 userStory2Page;

    /**
     * Configura o ambiente de teste antes de cada execução, inicializando o ChromeDriver
     * e instanciando a classe Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        userStory2Page = new UserStory2(driver);
    }

    /**
     * Testa a seleção e entrada no modo de jogo online / com amigo.
     * Inclui pausas para simular o comportamento visual de um utilizador humano.
     *
     * @throws InterruptedException Caso a pausa de execução seja interrompida.
     */
    @Test
    public void testPlayWithFriendOnline() throws InterruptedException {
        // 1. Abrir o site
        userStory2Page.openPage();
        Thread.sleep(1500);

        // 2. Entrar no modo de jogo online / amigo
        userStory2Page.clickPlayOnline();
        Thread.sleep(2000);

        // 3. Validar que o navegador permanece no domínio do jogo
        String currentUrl = userStory2Page.getCurrentUrl();
        assertNotNull(currentUrl, "O URL atual não deve ser nulo.");
        assertTrue(currentUrl.contains("papergames.io"), "O URL deve pertencer ao domínio papergames.io.");
    }

    /**
     * Encerra a sessão do navegador após a conclusão de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
