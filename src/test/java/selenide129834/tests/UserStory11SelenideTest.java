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
import selenide129834.pages.UserStory11Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide e Allure para o cenário {@code UserStoryTest11}
 * do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Valida a abertura da página principal, o acesso às Definições, a desativação do Som,
 * a alternância do Dark Mode e o fecho do modal no botão "X", recorrendo aos padrões
 * Page Object Model e Page Factory ({@link UserStory11Page}).
 */
@Epic("Battleship Online")
@Feature("Definições e Personalização")
public class UserStory11SelenideTest {

    private UserStory11Page userStory11Page;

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
        userStory11Page = page(UserStory11Page.class);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Executa o fluxo completo do cenário {@code UserStoryTest11} em Selenide:
     * <ol>
     *     <li>Abrir a página principal ({@code https://papergames.io/en/battleship}).</li>
     *     <li>Clicar na roda das Definições.</li>
     *     <li>Desligar o Som.</li>
     *     <li>Alternar o interruptor de Dark Mode.</li>
     *     <li>Clicar no botão "X" para fechar o modal de Definições.</li>
     * </ol>
     */
    @Test
    @Story("US11 - Configurar Definições (Som e Dark Mode)")
    @DisplayName("US11 (Selenide): Abrir Definições, desligar Som, alternar Dark Mode e fechar modal")
    @Description("Abre o modal de Definições na página principal do Battleship, desativa o som, alterna o estado do Dark Mode e fecha o modal no botão 'X'.")
    public void testSettingsSoundAndDarkMode() {
        userStory11Page.openMainPage();

        userStory11Page.openSettings();
        assertTrue(userStory11Page.isSettingsDialogOpen(),
                "O modal de Definições deveria estar aberto após clicar na roda das definições.");

        boolean initialSoundState = userStory11Page.isSoundEnabled();
        userStory11Page.toggleSound();
        boolean updatedSoundState = userStory11Page.isSoundEnabled();
        assertNotEquals(initialSoundState, updatedSoundState,
                "O estado do interruptor de Som deveria mudar após o clique.");
        assertFalse(updatedSoundState,
                "O Som deveria ficar desligado após alternar o interruptor.");

        boolean initialDarkModeState = userStory11Page.isDarkModeEnabled();
        userStory11Page.toggleDarkMode();
        boolean updatedDarkModeState = userStory11Page.isDarkModeEnabled();
        assertNotEquals(initialDarkModeState, updatedDarkModeState,
                "O estado do interruptor de Dark Mode deveria mudar após o clique.");
        assertEquals(!initialDarkModeState, updatedDarkModeState,
                "O Dark Mode deveria ficar no estado oposto ao inicial após alternar o interruptor.");

        userStory11Page.closeSettings();
        assertTrue(userStory11Page.isSettingsDialogClosed(),
                "O modal de Definições deveria ficar fechado após clicar no botão 'X'.");
    }
}
