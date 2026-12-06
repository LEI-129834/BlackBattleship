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
import selenide129850.pages.UserStory6Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class (Selenide + Allure) da User Story 6: "Abandonar partida".
 */
@Epic("Battleship Online")
@Feature("Gestão de Partida")
class UserStory6SelenideTest {

    private static final String NICKNAME = "Frog";
    private UserStory6Page userStory6Page;

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1002x696";
        Configuration.timeout = 15000;
        userStory6Page = page(UserStory6Page.class);
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("US06 - Abandonar partida com confirmação")
    @DisplayName("US6 (Selenide): abandonar partida contra o robot e voltar ao ecrã inicial")
    @Description("Inicia partida contra o robot, clica em abandonar, confirma no modal e valida o regresso ao menu.")
    void abandonMatchAgainstRobot() {
        userStory6Page.openPage()
                .startGameAgainstRobot(NICKNAME)
                .clickLeaveMatch();

        assertTrue(userStory6Page.isLeaveConfirmationDisplayed(),
                "Devia aparecer a confirmação para abandonar a partida");

        userStory6Page.confirmLeaveMatch();
        assertTrue(userStory6Page.isBackOnHomeScreen(),
                "Depois de confirmar o abandono, o jogo devia voltar ao ecrã inicial");
    }
}