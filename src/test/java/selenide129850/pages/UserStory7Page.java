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
 * Page Object Class (Selenide) da User Story 7: "Consultar regras e estratégias".
 */
public class UserStory7Page {

    public static final String URL = "https://papergames.io/en/battleship";
    private static final long PAUSE_MS = 600;

    private final SelenideElement consentButton = $(".fc-cta-consent > .fc-button-label");
    private final SelenideElement pageTitle = $("h1");

    private final SelenideElement rulesHeading =
            $(By.xpath("//h2[normalize-space()='Rules of Battleship game online']"));
    private final SelenideElement giftsSubheading =
            $(By.xpath("//h3[normalize-space()='Gifts']"));
    private final SelenideElement weaponsSubheading =
            $(By.xpath("//h3[normalize-space()='Weapons']"));

    private final SelenideElement strategyHeading =
            $(By.xpath("//h2[normalize-space()='Battleships strategy: tactics to win']"));
    private final SelenideElement targetingSubheading =
            $(By.xpath("//h3[normalize-space()='Targeting effectively']"));

    /**
     * Abre a página inicial do jogo e aceita o aviso de cookies.
     *
     * @return a própria instância da página
     */
    public UserStory7Page openPage() {
        open(URL);
        pageTitle.shouldBe(visible);
        acceptCookiesIfShown(6);
        sleep(PAUSE_MS);
        return this;
    }

    /**
     * Obtém o texto do título principal da página.
     *
     * @return o texto do título {@code h1}
     */
    public String getPageTitle() {
        return pageTitle.shouldBe(visible).getText().trim();
    }

    /**
     * Faz scroll até à secção de regras e devolve o texto do cabeçalho.
     *
     * @return o título da secção de regras
     */
    public String scrollToRulesAndGetHeading() {
        rulesHeading.scrollIntoView("{block: 'center'}").shouldBe(visible);
        sleep(PAUSE_MS);
        return rulesHeading.getText().trim();
    }

    /**
     * Verifica se a subsecção "Gifts" existe na página.
     *
     * @return {@code true} se existir
     */
    public boolean isGiftsSubsectionPresent() {
        return giftsSubheading.exists();
    }

    /**
     * Verifica se a subsecção "Weapons" existe na página.
     *
     * @return {@code true} se existir
     */
    public boolean isWeaponsSubsectionPresent() {
        return weaponsSubheading.exists();
    }

    /**
     * Faz scroll até à secção de estratégias e devolve o texto do cabeçalho.
     *
     * @return o título da secção de estratégias
     */
    public String scrollToStrategyAndGetHeading() {
        strategyHeading.scrollIntoView("{block: 'center'}").shouldBe(visible);
        sleep(PAUSE_MS);
        return strategyHeading.getText().trim();
    }

    /**
     * Verifica se a subsecção "Targeting effectively" existe na página.
     *
     * @return {@code true} se existir
     */
    public boolean isTargetingSubsectionPresent() {
        return targetingSubheading.exists();
    }

    private void acceptCookiesIfShown(int seconds) {
        try {
            consentButton.shouldBe(interactable, Duration.ofSeconds(seconds)).click();
            consentButton.should(Condition.disappear);
        } catch (Throwable ignored) {
        }
    }
}