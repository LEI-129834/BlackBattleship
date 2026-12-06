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
import selenide129834.pages.UserStory10Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide e Allure para o cenário {@code UserStoryTest10}
 * do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Valida a abertura da página principal do Battleship em PaperGames.io e a navegação
 * para a secção "My tournaments", recorrendo aos padrões Page Object Model e Page Factory ({@link UserStory10Page}).
 */
@Epic("Battleship Online")
@Feature("Navegação e Torneios")
public class UserStory10SelenideTest {

    private UserStory10Page userStory10Page;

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
        userStory10Page = page(UserStory10Page.class);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Executa o fluxo completo do cenário {@code UserStoryTest10} em Selenide:
     * <ol>
     *     <li>Abrir a página principal ({@code https://papergames.io/en/battleship}).</li>
     *     <li>Clicar na ligação "My tournaments".</li>
     * </ol>
     */
    @Test
    @Story("US10 - Consultar os Meus Torneios")
    @DisplayName("US10 (Selenide): Abrir página principal e navegar para My tournaments")
    @Description("Abre a página principal do Battleship em PaperGames.io, clica na opção 'My tournaments' e valida o carregamento da secção de torneios.")
    public void testNavigateToMyTournaments() {
        userStory10Page.openMainPage();
        assertTrue(userStory10Page.isMyTournamentsLinkVisible(),
                "A ligação 'My tournaments' deveria estar visível na página principal.");
        assertTrue(userStory10Page.isBattleshipLobbyVisible(),
                "O lobby principal do Battleship deveria estar visível antes da navegação.");

        userStory10Page.clickMyTournaments();
        assertFalse(userStory10Page.isBattleshipLobbyVisible(),
                "O lobby principal do Battleship deveria deixar de estar visível após clicar em 'My tournaments'.");
        assertTrue(userStory10Page.isMyTournamentsSectionLoaded(),
                "A secção 'My tournaments' (ou o respetivo aviso de autenticação) deveria estar carregada. URL atual: "
                        + userStory10Page.getCurrentUrl());
    }
}
