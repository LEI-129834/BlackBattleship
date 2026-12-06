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
import selenide129850.pages.UserStory8Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class (Selenide + Allure) da User Story 8: "Consultar Perguntas Frequentes (FAQ)".
 */
@Epic("Battleship Online")
@Feature("Conteúdo Informativo")
class UserStory8SelenideTest {

    private UserStory8Page userStory8Page;

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1366x768";
        Configuration.timeout = 10000;
        userStory8Page = page(UserStory8Page.class);
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("US08 - Consultar Perguntas Frequentes (FAQ)")
    @DisplayName("US8 (Selenide): validar secção FAQ e respostas associadas")
    @Description("Faz scroll até à secção Frequently asked questions e valida as perguntas e respostas.")
    void checkFaqSection() {
        userStory8Page.openPage();

        assertEquals("Frequently asked questions", userStory8Page.scrollToFaqAndGetHeading(),
                "O título da secção FAQ devia estar visível");
        assertTrue(userStory8Page.isFirstQuestionPresent(), "A primeira pergunta devia estar presente");
        assertTrue(userStory8Page.isFirstAnswerPresent(), "A resposta da primeira pergunta devia estar presente");
        assertTrue(userStory8Page.isLastQuestionPresent(), "A última pergunta devia estar presente");
        assertTrue(userStory8Page.isLastAnswerPresent(), "A resposta da última pergunta devia estar presente");
    }
}