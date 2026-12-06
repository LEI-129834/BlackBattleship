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
import selenide129850.pages.UserStory5Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class (Selenide + Allure) da User Story 5: "Usar Big Missile".
 */
@Epic("Battleship Online")
@Feature("Armas Especiais")
class UserStory5SelenideTest {

    private static final String NICKNAME = "Frog";
    private UserStory5Page userStory5Page;

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1002x696";
        Configuration.timeout = 15000;
        userStory5Page = page(UserStory5Page.class);
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("US05 - Selecionar e disparar Big Missile")
    @DisplayName("US5 (Selenide): selecionar o Big Missile e dispará-lo sobre o tabuleiro")
    @Description("Inicia partida contra o robot, seleciona o Big Missile e dispara na célula (4,4).")
    void useBigMissile() {
        userStory5Page.openPage()
                .startGameAgainstRobot(NICKNAME);

        assertTrue(userStory5Page.isBigMissileAvailable(),
                "O Big Missile devia estar visível na barra de armas");

        userStory5Page.selectBigMissile();
        assertTrue(userStory5Page.isWeaponSelected(),
                "O Big Missile devia ficar selecionado");

        userStory5Page.fireAtTargetCell();
        assertTrue(userStory5Page.isBigMissileAvailable(),
                "Depois de disparar, a barra de armas deve continuar visível");
    }
}