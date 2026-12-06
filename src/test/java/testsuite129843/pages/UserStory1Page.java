package testsuite129843.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.title;

/**
 * Page Object Class em Selenide correspondente ao cenário UserStoryTest1 (Jogar contra o Robot).
 */
public class UserStory1Page {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";
    private final SelenideElement playVsRobotButton = $(".w-100:nth-child(2) > .btn > .front");

    /**
     * Abre a página principal do jogo Batalha Naval.
     */
    public void openPage() {
        open(PAGE_URL);
    }

    /**
     * Clica no botão "Play vs Robot" após verificar que está visível.
     */
    public void clickPlayVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
    }

    /**
     * Obtém o título atual da página no browser.
     *
     * @return Título da página.
     */
    public String getPageTitle() {
        return title();
    }
}