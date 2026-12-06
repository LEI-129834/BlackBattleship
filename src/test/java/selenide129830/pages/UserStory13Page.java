package selenide129830.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object Class (Selenide + Page Factory) para a UserStory13 (Ver Ranking Diário).
 */
public class UserStory13Page {

    @FindBy(css = ".text-end > .btn")
    private SelenideElement seeAllButton;

    /**
     * Remove do DOM qualquer overlay de consentimento de cookies que bloqueie interações.
     */
    public void dismissOverlays() {
        executeJavaScript("document.querySelectorAll('.fc-consent-root, .fc-dialog-overlay').forEach(el => el.remove());");
    }

    /**
     * Clica no botão "See all" para expandir o ranking diário e valida o redirecionamento.
     */
    public void clickSeeAllDailyLeaderboard() {
        dismissOverlays();
        seeAllButton.should(exist).scrollIntoView("{block: 'center'}").click(ClickOptions.usingJavaScript());
        webdriver().shouldHave(urlContaining("/en/t/"));
    }
}