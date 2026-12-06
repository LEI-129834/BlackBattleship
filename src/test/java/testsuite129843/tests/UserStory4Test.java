package testsuite129843.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testsuite129843.pages.UserStory4Page;

/**
 * Classe de testes JUnit 5 com Selenide para validar o cenário UserStoryTest4 (Disparar o tiro simples).
 */
public class UserStory4Test {

    private UserStory4Page page;

    @BeforeAll
    public static void globalSetUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        page = new UserStory4Page();
    }

    /**
     * Testa o disparo de um míssil simples numa célula do tabuleiro adversário.
     */
    @Test
    public void testFireSingleShot() {
        page.openPage();
        page.startGameAgainstRobot("Peuga");
        page.confirmFleetSetupIfPresent();
        page.fireSingleShot();
        page.verifyBoardIsVisible();
    }
}