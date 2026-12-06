package selenide129850.tests;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import selenide129850.pages.UserStory7Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class (Selenide + Allure) da User Story 7: "Consultar regras e estratégias".
 */
@Epic("Battleship Online")
@Feature("Conteúdo Informativo")
class UserStory7SelenideTest {

    private UserStory7Page userStory7Page;

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1366x768";
        Configuration.timeout = 10000;
        userStory7Page = page(UserStory7Page.class);
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("US07 - Consultar Regras e Estratégias")
    @DisplayName("US7 (Selenide): validar título da página e secções de regras e estratégias")
    @Description("Valida o título principal e faz scroll até às secções de regras (Gifts, Weapons) e estratégias.")
    void checkRulesAndStrategySections() {
        userStory7Page.openPage();

        assertEquals("Battleship Online", userStory7Page.getPageTitle(),
                "O título principal da página devia ser 'Battleship Online'");

        assertEquals("Rules of Battleship game online", userStory7Page.scrollToRulesAndGetHeading(),
                "O título da secção de regras devia estar visível");
        assertTrue(userStory7Page.isGiftsSubsectionPresent(), "A subsecção 'Gifts' devia estar presente");
        assertTrue(userStory7Page.isWeaponsSubsectionPresent(), "A subsecção 'Weapons' devia estar presente");

        assertEquals("Battleships strategy: tactics to win", userStory7Page.scrollToStrategyAndGetHeading(),
                "O título da secção de estratégias devia estar visível");
        assertTrue(userStory7Page.isTargetingSubsectionPresent(),
                "A subsecção 'Targeting effectively' devia estar presente");
    }
}