package testsuite129843.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide correspondente ao cenário UserStoryTest3 (Definir o Nickname).
 */
public class UserStory3Page {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";
    private final SelenideElement gameOptionButton = $(".w-100:nth-child(1) .flex-grow-1");
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement confirmNicknameButton = $(".p-3 > .btn");

    /**
     * Abre a página principal do jogo Batalha Naval.
     */
    public void openPage() {
        open(PAGE_URL);
    }

    /**
     * Seleciona a opção de jogo na página inicial para abrir o diálogo de registo.
     */
    public void selectGameOption() {
        gameOptionButton.shouldBe(visible).click();
    }

    /**
     * Introduz o nickname no campo de texto.
     *
     * @param nickname Nome de utilizador a definir.
     */
    public void enterNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
    }

    /**
     * Confirma o nickname introduzido e valida que o diálogo fecha.
     */
    public void confirmNickname() {
        confirmNicknameButton.shouldBe(visible).click();
        nicknameInput.should(disappear);
    }
}