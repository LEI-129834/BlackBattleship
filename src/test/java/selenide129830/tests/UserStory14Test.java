package selenide129830.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import selenide129830.pages.UserStory14Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Classe de testes de aceitação (Selenide + JUnit) para a UserStory14.
 */
public class UserStory14Test {

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1440x900";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @Test
    public void testUserStory14() {
        UserStory14Page page = open(BASE_URL, UserStory14Page.class);
        page.clickLearnMoreGeneralRanking();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}