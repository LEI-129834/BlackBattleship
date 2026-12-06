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
import selenide129834.pages.UserStory9Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide e Allure para o cenário {@code UserStoryTest9}
 * do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Valida a abertura da página principal do Battleship em PaperGames.io e o clique em "Play vs Robot",
 * recorrendo aos padrões Page Object Model e Page Factory ({@link UserStory9Page}).
 */
@Epic("Battleship Online")
@Feature("Modos de Jogo e Arranque de Partida")
public class UserStory9SelenideTest {

    private UserStory9Page userStory9Page;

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
        userStory9Page = page(UserStory9Page.class);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Executa o fluxo completo do cenário {@code UserStoryTest9} em Selenide:
     * <ol>
     *     <li>Abrir a página principal ({@code https://papergames.io/en/battleship}).</li>
     *     <li>Clicar no botão "Play vs Robot".</li>
     * </ol>
     */
    @Test
    @Story("US09 - Aceder à Página Principal e Iniciar Modo Robot")
    @DisplayName("US9 (Selenide): Abrir página principal e clicar em Play vs Robot")
    @Description("Abre a página principal do Battleship em PaperGames.io, verifica a visibilidade do botão 'Play vs Robot' e valida o início do fluxo de jogo contra o computador.")
    public void testPlayVsRobot() {
        userStory9Page.openMainPage();
        assertTrue(userStory9Page.isPlayVsRobotButtonVisible(),
                "O botão 'Play vs Robot' deveria estar visível na página principal.");

        userStory9Page.clickPlayVsRobot();
        assertTrue(userStory9Page.hasInitiatedPlayVsRobotFlow(),
                "O clique em 'Play vs Robot' deveria iniciar a partida ou abrir o diálogo de entrada no jogo. URL atual: "
                        + userStory9Page.getCurrentUrl());
    }
}
