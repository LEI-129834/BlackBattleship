package selenium129843;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import selenium129843.UserStory1;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para validar o cenário UserStoryTest1 (Jogar contra o Robot),
 * utilizando o padrão de desenho Page Object Model.
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 userStory1Page;

    /**
     * Configura o ambiente de teste antes de cada execução, inicializando o ChromeDriver
     * e instanciando a classe Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        userStory1Page = new UserStory1(driver);
    }

    /**
     * Testa a funcionalidade de abrir o site e iniciar o modo de jogo contra o robot.
     * Inclui pausas para simular o comportamento visual de um utilizador humano.
     *
     * @throws InterruptedException Caso a pausa de execução seja interrompida.
     */
    @Test
    public void testPlayVsRobot() throws InterruptedException {
        // 1. Abrir o site
        userStory1Page.openPage();
        Thread.sleep(1500);

        // 2. Entrar no modo Play vs Robot
        userStory1Page.clickPlayVsRobot();
        Thread.sleep(2000);

        // 3. Validar que a página carregou corretamente
        String title = userStory1Page.getCurrentPageTitle();
        assertNotNull(title, "O título da página não deve ser nulo.");
        assertTrue(title.toLowerCase().contains("battleship"), "O título deve conter 'Battleship'.");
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
