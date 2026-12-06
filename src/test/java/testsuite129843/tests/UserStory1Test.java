package testsuite129843.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testsuite129843.pages.UserStory1Page;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide para validar o cenário UserStoryTest1 (Jogar contra o Robot).
 */
public class UserStory1Test {

    private UserStory1Page page;

    @BeforeAll
    public static void globalSetUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        page = new UserStory1Page();
    }

    /**
     * Testa a abertura do site e a entrada no modo de jogo contra o robot.
     */
    @Test
    public void testPlayVsRobot() {
        page.openPage();
        page.clickPlayVsRobot();

        String title = page.getPageTitle();
        assertNotNull(title, "O título da página não deve ser nulo.");
        assertTrue(title.toLowerCase().contains("battleship"), "O título deve conter 'Battleship'.");
    }
}