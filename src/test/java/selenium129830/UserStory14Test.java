package selenium129830;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação em JUnit para o cenário UserStory14.
 * Utiliza a classe Page Object {@link UserStory14} para executar os passos de teste.
 */
public class UserStory14Test {

    private WebDriver driver;
    private UserStory14 userStory14Page;

    /**
     * Inicializa o WebDriver do Chrome e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory14Page = new UserStory14(driver);
    }

    /**
     * Testa a navegação até aos detalhes do ranking geral ("Learn more")
     * e valida o redirecionamento para a página informativa do sistema Ranka.
     *
     * @throws InterruptedException Caso a pausa de visualização seja interrompida.
     */
    @Test
    public void testUserStory2() throws InterruptedException {
        // Aceder à página inicial do jogo e definir dimensão da janela
        userStory14Page.openPage();
        Thread.sleep(1500);

        // Clicar no Learn more
        userStory14Page.clickLearnMoreGeneralRanking();
        Thread.sleep(2000);

        // Validar que navegou para a página de informação do ranking geral
        assertTrue(userStory14Page.getCurrentUrl().contains("/en/blog/ranka"),
                "O URL deveria conter '/en/blog/ranka' após clicar em 'Learn more'.");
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
