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
 * Page Test Class da user story 5: "Usar Big Missile" (cenário UserStoryTest5).
 * <p>
 * Os testes verificam o estado da barra de armas e nunca o resultado das jogadas, que é
 * aleatório. As operações sobre a página estão em {@link UserStory5}.
 */
class UserStory5Test {

    private static final String NICKNAME = "Frog";

    private WebDriver driver;
    private UserStory5 page;

    /** Abre o Chrome com o tamanho de janela usado na gravação. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1002, 696));
        page = new UserStory5(driver);
    }

    /** Fecha o navegador no fim de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US5: o Big Missile está disponível no início de um jogo contra o robot")
    void bigMissileIsAvailable() {
        page.open();
        page.startGameAgainstRobot(NICKNAME);

        assertTrue(page.isBigMissileAvailable(), "O Big Missile devia estar na barra de armas");
    }

    @Test
    @DisplayName("US5: selecionar o Big Missile e dispará-lo sobre uma casa do tabuleiro")
    void useBigMissile() {
        page.open();
        page.startGameAgainstRobot(NICKNAME);
        assertTrue(page.isBigMissileAvailable(), "O Big Missile devia estar na barra de armas");

        page.selectBigMissile();
        assertTrue(page.isWeaponSelected(), "O Big Missile devia ficar selecionado");

        page.fireAtTargetCell();
        assertTrue(page.isBigMissileAvailable(),
                "Depois de disparar, o jogo devia continuar com a barra de armas visível");
    }
}