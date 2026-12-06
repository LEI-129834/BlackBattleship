package selenide129850.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.interactable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class (Selenide) da User Story 5: "Usar Big Missile".
 */
public class UserStory5Page {

    public static final String URL = "https://papergames.io/en/battleship";
    private static final long PAUSE_MS = 700;

    private final SelenideElement pageTitle = $("h1");
    private final SelenideElement consentButton = $(".fc-cta-consent > .fc-button-label");
    private final SelenideElement playVsRobotButton =
            $(By.xpath("//button[.//span[normalize-space()='Play vs robot']]"));
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement nicknameConfirmButton = $(".p-3 > .btn");
    private final SelenideElement weaponBar = $(".weapon-button");
    private final SelenideElement bigMissileButton = $(".weapon-button:nth-child(3)");
    private final SelenideElement bigMissileIcon = $(".weapon-button:nth-child(3) > img");
    private final SelenideElement selectedWeapon = $(".is-selected");
    private final ElementsCollection targetCells = $$("td.cell-4-4");

    /**
     * Abre a página inicial do jogo e aceita o aviso de cookies, se surgir.
     *
     * @return a própria instância da página para encadeamento fluente
     */
    public UserStory5Page openPage() {
        open(URL);
        pageTitle.shouldBe(visible);
        acceptCookiesIfShown(8);
        sleep(PAUSE_MS);
        return this;
    }

    /**
     * Inicia uma partida contra o robot, preenchendo o nickname caso seja solicitado.
     *
     * @param nickname o nome de convidado a utilizar
     * @return a própria instância da página
     */
    public UserStory5Page startGameAgainstRobot(String nickname) {
        clickSafely(playVsRobotButton);
        sleep(PAUSE_MS);
        acceptCookiesIfShown(3);
        enterNicknameIfAsked(nickname);
        weaponBar.shouldBe(visible);
        sleep(PAUSE_MS);
        return this;
    }

    /**
     * Verifica se o botão do Big Missile está visível na barra de armas.
     *
     * @return {@code true} se estiver visível
     */
    public boolean isBigMissileAvailable() {
        return bigMissileButton.shouldBe(visible).isDisplayed();
    }

    /**
     * Seleciona o Big Missile na barra de armas.
     *
     * @return a própria instância da página
     */
    public UserStory5Page selectBigMissile() {
        clickSafely(bigMissileIcon);
        sleep(PAUSE_MS);
        return this;
    }

    /**
     * Verifica se existe uma arma selecionada na barra.
     *
     * @return {@code true} se alguma arma estiver marcada como selecionada
     */
    public boolean isWeaponSelected() {
        return selectedWeapon.exists();
    }

    /**
     * Dispara a arma selecionada sobre a casa (4,4) visível do tabuleiro do adversário.
     *
     * @return a própria instância da página
     */
    public UserStory5Page fireAtTargetCell() {
        SelenideElement visibleTarget = targetCells.filter(visible).last();
        visibleTarget.shouldBe(visible).hover().click();
        sleep(PAUSE_MS);
        return this;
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
            // O banner de cookies não apareceu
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
            // Não pediu nickname
        }
    }
}