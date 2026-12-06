package selenide129830.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object Class (Selenide + Page Factory) para a UserStory15 (Ver Loja e Planos / Shop & Pricing).
 */
public class UserStory15Page {

    @FindBy(css = "a[href*='/en/shop']")
    private SelenideElement shopLink;

    @FindBy(css = "a[href*='/en/pricing/gruppo']")
    private SelenideElement pricingLink;

    /**
     * Remove do DOM qualquer overlay de consentimento de cookies que bloqueie interações.
     */
    public void dismissOverlays() {
        executeJavaScript("document.querySelectorAll('.fc-consent-root, .fc-dialog-overlay').forEach(el => el.remove());");
    }

    /**
     * Clica na opção "Shop" e aguarda a atualização do URL.
     */
    public void clickShop() {
        dismissOverlays();
        shopLink.should(exist).click(ClickOptions.usingJavaScript());
        webdriver().shouldHave(urlContaining("/en/shop"));
    }

    /**
     * Clica na opção "Pricing" e aguarda a atualização do URL.
     */
    public void clickPricing() {
        dismissOverlays();
        pricingLink.should(exist).click(ClickOptions.usingJavaScript());
        webdriver().shouldHave(urlContaining("/en/pricing/gruppo"));
    }
}