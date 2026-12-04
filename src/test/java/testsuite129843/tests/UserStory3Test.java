package testsuite129843.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testsuite129843.pages.UserStory3Page;

/**
 * Classe de testes JUnit 5 com Selenide para validar o cenário UserStoryTest3 (Definir o Nickname).
 */
public class UserStory3Test {

    private UserStory3Page page;

    @BeforeAll
    public static void globalSetUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        page = new UserStory3Page();
    }

    /**
     * Testa o fluxo completo de definição e aprovação de um nickname de jogador.
     */
    @Test
    public void testSetNickname() {
        page.openPage();
        page.selectGameOption();
        page.enterNickname("Peuga");
        page.confirmNickname();
    }
}
