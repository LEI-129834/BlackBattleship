package testsuite129843.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide correspondente ao cenário UserStoryTest2 (Jogar com um Amigo / Modo Online).
 */
public class UserStory2Page {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";
    private final SelenideElement playOnlineButton = $(".w-100:nth-child(1) > .btn-lg > .front");

    /**
     * Abre a página principal do jogo Batalha Naval.
     */
    public void openPage() {
        open(PAGE_URL);
    }

    /**
     * Seleciona o modo de jogo online / com amigo.
     */
    public void clickPlayOnline() {
        playOnlineButton.shouldBe(visible).click();
    }

    /**
     * Obtém o URL atual do navegador.
     *
     * @return Endereço URL atual.
     */
    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }
}