package selenide129830.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object Class (Selenide + Page Factory) para a UserStory14 (Ver Ranking Geral / Ranka).
 */
public class UserStory14Page {

    @FindBy(css = "p > a[href*='/en/blog/ranka']")
    private SelenideElement learnMoreLink;

    /**
     * Remove do DOM qualquer overlay de consentimento de cookies que bloqueie interações.
     */
    public void dismissOverlays() {
        executeJavaScript("document.querySelectorAll('.fc-consent-root, .fc-dialog-overlay').forEach(el => el.remove());");
    }

    /**
     * Clica na ligação "Learn more" do ranking geral de 30 dias e valida o redirecionamento.
     */
    public void clickLearnMoreGeneralRanking() {
        dismissOverlays();
        learnMoreLink.should(exist).scrollIntoView("{block: 'center'}").click(ClickOptions.usingJavaScript());
        webdriver().shouldHave(urlContaining("/en/blog/ranka"));
    }
}