package testsuite129843.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide correspondente ao cenário UserStoryTest4 (Disparar o tiro simples).
 */
public class UserStory4Page {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";
    private final SelenideElement playVsRobotButton = $(".w-100:nth-child(2) > .btn > .front");
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement confirmNicknameButton = $(".p-3 > .btn");
    private final ElementsCollection startBattleButtons = $$("app-battleship-setup button.btn-primary, app-battleship-setup .btn");
    private final SelenideElement opponentBoardCell = $("app-battleship-board td, .hover");

    /**
     * Abre a página principal do jogo Batalha Naval.
     */
    public void openPage() {
        open(PAGE_URL);
    }

    /**
     * Inicia o modo contra o robot e preenche o nickname caso o diálogo seja apresentado.
     *
     * @param nickname Nome de utilizador a utilizar.
     */
    public void startGameAgainstRobot(String nickname) {
        playVsRobotButton.shouldBe(visible).click();
        if (nicknameInput.isDisplayed()) {
            nicknameInput.setValue(nickname);
            confirmNicknameButton.shouldBe(visible).click();
        }
    }

    /**
     * Confirma a disposição da frota caso o botão de início esteja presente.
     */
    public void confirmFleetSetupIfPresent() {
        for (SelenideElement btn : startBattleButtons) {
            if (btn.isDisplayed()) {
                btn.click();
                break;
            }
        }
    }

    /**
     * Dispara um míssil simples numa célula do tabuleiro adversário.
     */
    public void fireSingleShot() {
        opponentBoardCell.shouldBe(visible).click();
    }

    /**
     * Valida que o tabuleiro permanece visível após o disparo.
     */
    public void verifyBoardIsVisible() {
        opponentBoardCell.shouldBe(visible);
    }
}