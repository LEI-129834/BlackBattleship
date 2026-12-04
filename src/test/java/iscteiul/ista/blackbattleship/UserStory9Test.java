package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para o cenário {@code UserStoryTest9} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Valida a abertura da página principal do Battleship em PaperGames.io e o clique no botão "Play vs Robot",
 * delegando todas as interações e localizadores ao Page Object {@link UserStory9}.
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 userStory9;

    /**
     * Inicializa o navegador Chrome, define a dimensão de janela registada no {@code .side}
     * ({@code 1499x792}) e instancia o Page Object {@link UserStory9} antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1499, 792));
        userStory9 = new UserStory9(driver);
    }

    /**
     * Encerra de forma segura a sessão do navegador após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Executa o fluxo completo do cenário {@code UserStoryTest9}:
     * <ol>
     *     <li>"Abri a página principal" ({@code https://papergames.io/en/battleship}).</li>
     *     <li>"Carreguei em Play vs Robot".</li>
     * </ol>
     * Verifica que o botão "Play vs Robot" está visível e que o clique despoleta a transição
     * para o fluxo de partida contra o robot.
     */
    @Test
    @DisplayName("UserStoryTest9: Abrir página principal e clicar em Play vs Robot")
    public void testPlayVsRobot() {
        userStory9.openMainPage();
        assertTrue(userStory9.isPlayVsRobotButtonVisible(),
                "O botão 'Play vs Robot' deveria estar visível na página principal.");

        userStory9.clickPlayVsRobot();
        assertTrue(userStory9.hasInitiatedPlayVsRobotFlow(),
                "O clique em 'Play vs Robot' deveria iniciar a partida ou abrir o diálogo de entrada no jogo. URL atual: "
                        + userStory9.getCurrentUrl());
    }
}
