package selenide129834.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import selenide129834.pages.UserStory12Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide e Allure para o cenário {@code UserStoryTest12}
 * do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Valida a abertura da página principal do Battleship em PaperGames.io, o clique em "Home"
 * para aceder ao menu de jogos e a abertura do jogo "Tic Tac Toe", recorrendo aos padrões
 * Page Object Model e Page Factory ({@link UserStory12Page}).
 */
@Epic("Battleship Online")
@Feature("Catálogo de Jogos")
public class UserStory12SelenideTest {

    private UserStory12Page userStory12Page;

    @BeforeAll
    public static void globalSetUp() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1499x792";
        Configuration.timeout = 15000;
        userStory12Page = page(UserStory12Page.class);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Executa o fluxo completo do cenário {@code UserStoryTest12} em Selenide:
     * <ol>
     *     <li>Abrir a página principal ({@code https://papergames.io/en/battleship}).</li>
     *     <li>Clicar na opção "Home" (menu de jogos).</li>
     *     <li>Clicar no cartão do jogo "Tic Tac Toe".</li>
     * </ol>
     */
    @Test
    @Story("US12 - Navegar no Catálogo de Jogos (Home / Tic Tac Toe)")
    @DisplayName("US12 (Selenide): Abrir página principal, clicar em Home e abrir Tic Tac Toe")
    @Description("Abre a página principal do Battleship em PaperGames.io, acede ao menu de jogos através da opção 'Home' e navega para a página do jogo 'Tic Tac Toe'.")
    public void testNavigateHomeAndOpenTicTacToe() {
        userStory12Page.openMainPage();
        String initialUrl = userStory12Page.getCurrentUrl();

        userStory12Page.clickHome();
        assertTrue(userStory12Page.isTicTacToeGameVisible(),
                "O cartão do jogo 'Tic Tac Toe' deveria estar visível no menu de jogos.");

        userStory12Page.clickTicTacToe();
        assertNotEquals(initialUrl, userStory12Page.getCurrentUrl(),
                "O URL deveria mudar da página de Battleship para a página de Tic Tac Toe.");
        assertTrue(userStory12Page.isOnTicTacToePage(),
                "O navegador deveria estar na página do jogo 'Tic Tac Toe'. URL atual: "
                        + userStory12Page.getCurrentUrl());
    }
}
