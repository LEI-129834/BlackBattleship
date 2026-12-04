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

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para o cenário {@code UserStoryTest12} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Valida a abertura da página principal do Battleship em PaperGames.io, o clique em "Home"
 * para abrir o menu de jogos e a seleção do jogo "Tic Tac Toe", delegando todas as interações
 * ao Page Object {@link UserStory12}.
 */
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 userStory12;

    /**
     * Inicializa o navegador Chrome, define a dimensão de janela registada no {@code .side}
     * ({@code 1499x792}) e instancia o Page Object {@link UserStory12} antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1499, 792));
        userStory12 = new UserStory12(driver);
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
     * Executa o fluxo completo do cenário {@code UserStoryTest12}:
     * <ol>
     *     <li>"Abri a página Principal" ({@code https://papergames.io/en/battleship}).</li>
     *     <li>"Clique na opção \"Home\" -> Menu de Jogos".</li>
     *     <li>"Clique no Jogo TicTacToe".</li>
     * </ol>
     * Verifica que o menu de jogos apresenta o cartão "Tic Tac Toe" e que o clique navega
     * para a página do jogo "Tic Tac Toe".
     */
    @Test
    @DisplayName("UserStoryTest12: Abrir página principal, clicar em Home e abrir Tic Tac Toe")
    public void testNavigateHomeAndOpenTicTacToe() {
        userStory12.openMainPage();
        String initialUrl = userStory12.getCurrentUrl();

        userStory12.clickHome();
        assertTrue(userStory12.isTicTacToeGameVisible(),
                "O cartão do jogo 'Tic Tac Toe' deveria estar visível no menu de jogos.");

        userStory12.clickTicTacToe();
        assertNotEquals(initialUrl, userStory12.getCurrentUrl(),
                "O URL deveria mudar da página de Battleship para a página de Tic Tac Toe.");
        assertTrue(userStory12.isOnTicTacToePage(),
                "O navegador deveria estar na página do jogo 'Tic Tac Toe'. URL atual: "
                        + userStory12.getCurrentUrl());
    }
}
