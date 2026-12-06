package selenium129843;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import selenium129843.UserStory4;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para validar o cenário UserStoryTest4 (Disparar o tiro simples),
 * utilizando o padrão de desenho Page Object Model.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 userStory4Page;

    /**
     * Configura o ambiente de teste antes de cada execução, inicializando o ChromeDriver
     * e instanciando a classe Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        userStory4Page = new UserStory4(driver);
    }

    /**
     * Testa o disparo de um míssil simples numa quadrícula do tabuleiro adversário.
     * Inclui pausas para simular o comportamento visual de um utilizador humano.
     *
     * @throws InterruptedException Caso a pausa de execução seja interrompida.
     */
    @Test
    public void testFireSingleShot() throws InterruptedException {
        // 1. Abrir o site
        userStory4Page.openPage();
        Thread.sleep(1500);

        // 2. Selecionar o modo contra o robot e definir nickname se pedido
        userStory4Page.startGameAgainstRobot("Peuga");
        Thread.sleep(2000);

        // 3. Confirmar posição dos navios se necessário
        userStory4Page.confirmFleetSetupIfPresent();
        Thread.sleep(2000);

        // 4. Disparar o tiro simples numa célula do tabuleiro
        userStory4Page.fireSingleShot();
        Thread.sleep(1500);

        // 5. Validar que o tabuleiro continua ativo após o disparo
        assertTrue(userStory4Page.isBoardActive(), "O tabuleiro deve continuar ativo após disparar o tiro.");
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
