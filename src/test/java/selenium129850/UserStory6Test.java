package selenium129850;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da user story 6: "Abandonar / Reiniciar Partida" (cenário UserStoryTest6).
 * <p>
 * Os testes verificam o diálogo de confirmação e o ecrã seguinte, e nunca o resultado do jogo.
 * As operações sobre a página estão em {@link UserStory6}.
 */
class UserStory6Test {

    private static final String NICKNAME = "Frog";

    private WebDriver driver;
    private UserStory6 page;

    /** Abre o Chrome com o tamanho de janela usado na gravação. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1002, 696));
        page = new UserStory6(driver);
    }

    /** Fecha o navegador no fim de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US6: abandonar um jogo contra o robot pede confirmação")
    void abandonAsksForConfirmation() {
        page.open();
        page.startGameAgainstRobot(NICKNAME);

        page.abandonGame();

        assertTrue(page.isAbandonConfirmationShown(), "Devia aparecer a confirmação do abandono");
    }

    @Test
    @DisplayName("US6: confirmar o abandono volta ao ecrã inicial")
    void abandonGameReturnsToHome() {
        page.open();
        page.startGameAgainstRobot(NICKNAME);
        page.abandonGame();
        assertTrue(page.isAbandonConfirmationShown(), "Devia aparecer a confirmação do abandono");

        page.confirmAbandon();

        assertTrue(page.isBackAtHome(), "Depois de abandonar, o jogo devia voltar ao ecrã inicial");
    }
}