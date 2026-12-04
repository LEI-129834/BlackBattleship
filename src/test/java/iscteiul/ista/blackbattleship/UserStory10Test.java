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

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para o cenário {@code UserStoryTest10} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Valida a abertura da página principal do Battleship em PaperGames.io e a navegação para
 * a secção "My tournaments", delegando todas as interações ao Page Object {@link UserStory10}.
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 userStory10;

    /**
     * Inicializa o navegador Chrome, define a dimensão de janela registada no {@code .side}
     * ({@code 1499x792}) e instancia o Page Object {@link UserStory10} antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1499, 792));
        userStory10 = new UserStory10(driver);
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
     * Executa o fluxo completo do cenário {@code UserStoryTest10}:
     * <ol>
     *     <li>"Abri a página principal" ({@code https://papergames.io/en/battleship}).</li>
     *     <li>"Clique em \"My Tournments\"".</li>
     * </ol>
     * Verifica que o lobby do Battleship deixa de estar visível e que a vista correspondente
     * à secção "My tournaments" é carregada com sucesso.
     */
    @Test
    @DisplayName("UserStoryTest10: Abrir página principal e navegar para My tournaments")
    public void testNavigateToMyTournaments() {
        userStory10.openMainPage();
        assertTrue(userStory10.isMyTournamentsLinkVisible(),
                "A ligação 'My tournaments' deveria estar visível na página principal.");
        assertTrue(userStory10.isBattleshipLobbyVisible(),
                "O lobby principal do Battleship deveria estar visível antes da navegação.");

        userStory10.clickMyTournaments();
        assertFalse(userStory10.isBattleshipLobbyVisible(),
                "O lobby principal do Battleship deveria deixar de estar visível após clicar em 'My tournaments'.");
        assertTrue(userStory10.isMyTournamentsSectionLoaded(),
                "A secção 'My tournaments' (ou o respetivo aviso de autenticação) deveria estar carregada. URL atual: "
                        + userStory10.getCurrentUrl());
    }
}
