package selenide129850.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.interactable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class (Selenide) da User Story 6: "Abandonar partida".
 */
public class UserStory6Page {

    public static final String URL = "https://papergames.io/en/battleship";
    private static final long PAUSE_MS = 700;

    private final SelenideElement pageTitle = $("h1");
    private final SelenideElement consentButton = $(".fc-cta-consent > .fc-button-label");
    private final SelenideElement playVsRobotButton =
            $(By.xpath("//button[.//span[normalize-space()='Play vs robot']]"));
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement nicknameConfirmButton = $(".p-3 > .btn");
    private final SelenideElement weaponBar = $(".weapon-button");
    private final SelenideElement leaveMatchButton = $(".btn");
    private final SelenideElement confirmLeaveButton = $(".btn-danger");

    /**
     * Abre a página inicial do jogo e aceita os cookies.
     *
     * @return a própria instância da página
     */
    public UserStory6Page openPage() {
        open(URL);
        pageTitle.shouldBe(visible);
        acceptCookiesIfShown(8);
        sleep(PAUSE_MS);
        return this;
    }

    /**
     * Inicia uma partida contra o robot.
     *
     * @param nickname o nickname de convidado
     * @return a própria instância da página
     */
    public UserStory6Page startGameAgainstRobot(String nickname) {
        clickSafely(playVsRobotButton);
        sleep(PAUSE_MS);
        acceptCookiesIfShown(3);
        enterNicknameIfAsked(nickname);
        weaponBar.shouldBe(visible);
        sleep(PAUSE_MS);
        return this;
    }

    /**
     * Clica no botão de abandonar a partida em curso.
     *
     * @return a própria instância da página
     */
    public UserStory6Page clickLeaveMatch() {
        clickSafely(leaveMatchButton);
        sleep(PAUSE_MS);
        return this;
    }

    /**
     * Indica se o botão de confirmação de abandono está visível.
     *
     * @return {@code true} se o diálogo modal estiver visível
     */
    public boolean isLeaveConfirmationDisplayed() {
        return confirmLeaveButton.shouldBe(visible).isDisplayed();
    }

    /**
     * Confirma o abandono da partida.
     *
     * @return a própria instância da página
     */
    public UserStory6Page confirmLeaveMatch() {
        clickSafely(confirmLeaveButton);
        sleep(PAUSE_MS);
        return this;
    }

    /**
     * Verifica se o utilizador regressou ao ecrã inicial.
     *
     * @return {@code true} se o botão "Play vs robot" estiver visível
     */
    public boolean isBackOnHomeScreen() {
        return playVsRobotButton.shouldBe(visible).isDisplayed();
    }

    private void clickSafely(SelenideElement element) {
        try {
            element.shouldBe(interactable).click();
        } catch (Throwable e) {
            acceptCookiesIfShown(3);
            element.shouldBe(interactable).click();
        }
    }

    private void acceptCookiesIfShown(int seconds) {
        try {
            consentButton.shouldBe(interactable, Duration.ofSeconds(seconds)).click();
            consentButton.should(Condition.disappear);
        } catch (Throwable ignored) {
        }
    }

    private void enterNicknameIfAsked(String nickname) {
        try {
            nicknameInput.shouldBe(visible, Duration.ofSeconds(5));
            acceptCookiesIfShown(1);
            nicknameInput.setValue(nickname);
            clickSafely(nicknameConfirmButton);
            sleep(PAUSE_MS);
        } catch (Throwable ignored) {
        }
    }
}