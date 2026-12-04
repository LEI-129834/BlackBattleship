package selenium129850;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da user story 7: "Ler Regras e Estratégias" (cenário UserStoryTest7).
 * <p>
 * Contém apenas o código JUnit e as asserções; as operações sobre a página estão em
 * {@link UserStory7}.
 */
class UserStory7Test {

    private WebDriver driver;
    private UserStory7 page;

    /** Abre o Chrome com o tamanho de janela usado na gravação. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1366, 768));
        page = new UserStory7(driver);
    }

    /** Fecha o navegador no fim de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US7: a página inicial mostra a secção das regras e as suas subsecções")
    void readRules() {
        page.open();
        assertEquals("Battleship Online", page.getPageTitle());

        page.scrollToRules();

        assertEquals("Rules of Battleship game online", page.getRulesHeading());
        assertTrue(page.hasGiftsSection(), "Devia existir a subsecção Gifts");
        assertTrue(page.hasWeaponsSection(), "Devia existir a subsecção Weapons");
    }

    @Test
    @DisplayName("US7: a página inicial mostra a secção das estratégias")
    void readStrategies() {
        page.open();

        page.scrollToStrategies();

        assertEquals("Battleships strategy: tactics to win", page.getStrategyHeading());
        assertTrue(page.hasTargetingSection(), "Devia existir a subsecção Targeting effectively");
    }
}