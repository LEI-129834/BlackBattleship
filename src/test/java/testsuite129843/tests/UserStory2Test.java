package testsuite129843.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testsuite129843.pages.UserStory2Page;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide para validar o cenário UserStoryTest2 (Jogar com um Amigo / Modo Online).
 */
public class UserStory2Test {

    private UserStory2Page page;

    @BeforeAll
    public static void globalSetUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        page = new UserStory2Page();
    }

    /**
     * Testa a seleção e entrada no modo de jogo online / com amigo.
     */
    @Test
    public void testPlayWithFriendOnline() {
        page.openPage();
        page.clickPlayOnline();

        String currentUrl = page.getCurrentUrl();
        assertNotNull(currentUrl, "O URL atual não deve ser nulo.");
        assertTrue(currentUrl.contains("papergames.io"), "O URL deve pertencer ao domínio papergames.io.");
    }
}