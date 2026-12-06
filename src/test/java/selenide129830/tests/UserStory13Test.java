package selenide129830.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import selenide129830.pages.UserStory13Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Classe de testes de aceitação (Selenide + JUnit) para a UserStory13.
 */
public class UserStory13Test {

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1440x900";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @Test
    public void testUserStory13() {
        UserStory13Page page = open(BASE_URL, UserStory13Page.class);
        page.clickSeeAllDailyLeaderboard();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}