package selenide129830.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.closeWindow;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.switchTo;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.numberOfWindows;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object Class (Selenide + Page Factory) para a UserStory16 (Aceder a API, Changelog e Developers).
 */
public class UserStory16Page {

    @FindBy(css = "a[href*='/en/pricing/games-as-a-service']")
    private SelenideElement apiLink;

    @FindBy(css = "a[href*='/en/changelog']")
    private SelenideElement changelogLink;

    @FindBy(css = "a[href*='developers.papergames.io']")
    private SelenideElement developersLink;

    /**
     * Remove do DOM qualquer overlay de consentimento de cookies que bloqueie interações.
     */
    public void dismissOverlays() {
        executeJavaScript("document.querySelectorAll('.fc-consent-root, .fc-dialog-overlay').forEach(el => el.remove());");
    }

    /**
     * Clica na ligação "API" e valida o URL.
     */
    public void clickApi() {
        dismissOverlays();
        apiLink.should(exist).scrollIntoView("{block: 'center'}").click(ClickOptions.usingJavaScript());
        webdriver().shouldHave(urlContaining("/en/pricing/games-as-a-service"));
    }

    /**
     * Clica na ligação "Changelog" e valida o URL.
     */
    public void clickChangelog() {
        dismissOverlays();
        changelogLink.should(exist).scrollIntoView("{block: 'center'}").click(ClickOptions.usingJavaScript());
        webdriver().shouldHave(urlContaining("/en/changelog"));
    }

    /**
     * Clica em "Developers", muda para a nova janela/separador e valida o URL.
     */
    public void clickDevelopersAndSwitchToNewWindow() {
        dismissOverlays();
        developersLink.should(exist).scrollIntoView("{block: 'center'}").click(ClickOptions.usingJavaScript());
        webdriver().shouldHave(numberOfWindows(2));
        switchTo().window(1);
        webdriver().shouldHave(urlContaining("developers.papergames.io"));
    }

    /**
     * Fecha o separador atual (Developers) e regressa à janela principal.
     */
    public void closeDevelopersAndReturnToMain() {
        closeWindow();
        switchTo().window(0);
        webdriver().shouldHave(urlContaining("papergames.io"));
    }
}