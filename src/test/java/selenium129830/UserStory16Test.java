package selenium129830;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação em JUnit para o cenário UserStory16.
 * Utiliza a classe Page Object {@link UserStory16} para testar o acesso às páginas API, Changelog e Developers.
 */
public class UserStory16Test {

    private WebDriver driver;
    private UserStory16 userStory16Page;

    /**
     * Inicializa o WebDriver do Chrome e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory16Page = new UserStory16(driver);
    }

    /**
     * Testa a navegação pelas secções API, Changelog e Developers,
     * validando os respetivos URLs e a gestão de múltiplas janelas.
     *
     * @throws InterruptedException Caso a pausa de visualização seja interrompida.
     */
    @Test
    public void testUserStory4() throws InterruptedException {
        // Aceder à página inicial do jogo e definir dimensão da janela
        userStory16Page.openPage();
        Thread.sleep(1500);

        // Clicar no botão API e validar URL
        userStory16Page.clickApi();
        Thread.sleep(1500);
        assertTrue(userStory16Page.getCurrentUrl().contains("/en/pricing/games-as-a-service"),
                "O URL deveria conter '/en/pricing/games-as-a-service' após clicar em 'API'.");

        // Clicar no botão Changelog e validar URL
        userStory16Page.clickChangelog();
        Thread.sleep(1500);
        assertTrue(userStory16Page.getCurrentUrl().contains("/en/changelog"),
                "O URL deveria conter '/en/changelog' após clicar em 'Changelog'.");

        // Clicar no Developers, mudar para a nova janela e validar URL
        String rootWindow = userStory16Page.clickDevelopersAndSwitchWindow();
        Thread.sleep(2000);
        assertTrue(userStory16Page.getCurrentUrl().contains("developers.papergames.io"),
                "O URL deveria conter 'developers.papergames.io' na nova janela.");

        // Fechar janela Developers e voltar à janela original
        userStory16Page.closeCurrentWindowAndReturn(rootWindow);
        Thread.sleep(1000);
        assertTrue(userStory16Page.getCurrentUrl().contains("papergames.io"),
                "Deveria ter regressado à janela principal do papergames.io.");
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
