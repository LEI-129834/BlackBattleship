package selenium129830;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação em JUnit para o cenário selenium129830.UserStory13.
 * Utiliza a classe Page Object {@link UserStory13} para executar os passos de teste.
 */
public class UserStory13Test {

    private WebDriver driver;
    private UserStory13 userStory13Page;

    /**
     * Inicializa o WebDriver do Chrome e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory13Page = new UserStory13(driver);
    }

    /**
     * Testa a navegação até ao ranking diário através do botão "See all"
     * e valida o redirecionamento para a página da tabela completa.
     *
     * @throws InterruptedException Caso a pausa de visualização seja interrompida.
     */
    @Test
    public void testUserStory1() throws InterruptedException {
        // Aceder à página inicial do jogo e definir dimensão da janela
        userStory13Page.openPage();
        Thread.sleep(1500);

        // Clicar no botão See all para expandir o ranking diário
        userStory13Page.clickSeeAllDailyLeaderboard();
        Thread.sleep(2000);

        // Validar que navegou para a página de detalhe do torneio/ranking diário
        assertTrue(userStory13Page.getCurrentUrl().contains("/en/t/"),
                "O URL deveria conter '/en/t/' após clicar em 'See all'.");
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