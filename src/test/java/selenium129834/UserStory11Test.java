package selenium129834;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para o cenário {@code UserStoryTest11} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Valida a abertura da página principal, o acesso às Definições, a desativação do Som,
 * a alternância do Dark Mode e o fecho do modal no botão "X", delegando todas as interações
 * ao Page Object {@link UserStory11}.
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 userStory11;

    /**
     * Inicializa o navegador Chrome, define a dimensão de janela registada no {@code .side}
     * ({@code 1499x792}) e instancia o Page Object {@link UserStory11} antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1499, 792));
        userStory11 = new UserStory11(driver);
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
     * Executa o fluxo completo do cenário {@code UserStoryTest11}:
     * <ol>
     *     <li>"Abri a página Principal" ({@code https://papergames.io/en/battleship}).</li>
     *     <li>"Clique na Roda das Definições".</li>
     *     <li>"Desliguei o Som".</li>
     *     <li>"Clique no Dark Mode".</li>
     *     <li>"Clique no \"X\" para sair das Definições".</li>
     * </ol>
     * Verifica a abertura do modal, a alteração efetiva do estado do Som (desligado) e do
     * Dark Mode (invertendo o estado inicial), e o fecho completo do diálogo de Definições.
     */
    @Test
    @DisplayName("UserStoryTest11: Abrir Definições, desligar Som, alternar Dark Mode e fechar modal")
    public void testSettingsSoundAndDarkMode() {
        userStory11.openMainPage();

        userStory11.openSettings();
        assertTrue(userStory11.isSettingsDialogOpen(),
                "O modal de Definições deveria estar aberto após clicar na roda das definições.");

        boolean initialSoundState = userStory11.isSoundEnabled();
        userStory11.toggleSound();
        boolean updatedSoundState = userStory11.isSoundEnabled();
        assertNotEquals(initialSoundState, updatedSoundState,
                "O estado do interruptor de Som deveria mudar após o clique.");
        assertFalse(updatedSoundState,
                "O Som deveria ficar desligado após alternar o interruptor.");

        boolean initialDarkModeState = userStory11.isDarkModeEnabled();
        userStory11.toggleDarkMode();
        boolean updatedDarkModeState = userStory11.isDarkModeEnabled();
        assertNotEquals(initialDarkModeState, updatedDarkModeState,
                "O estado do interruptor de Dark Mode deveria mudar após o clique.");
        assertEquals(!initialDarkModeState, updatedDarkModeState,
                "O Dark Mode deveria ficar no estado oposto ao inicial após alternar o interruptor.");

        userStory11.closeSettings();
        assertTrue(userStory11.isSettingsDialogClosed(),
                "O modal de Definições deveria ficar fechado após clicar no botão 'X'.");
    }
}
