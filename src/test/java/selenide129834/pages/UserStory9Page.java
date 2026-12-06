package selenide129834.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.Selenide.title;

/**
 * Page Object Class em Selenide (com Page Factory {@code @FindBy}) correspondente ao cenário
 * {@code UserStoryTest9} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Encapsula a abertura da página principal do jogo Battleship na plataforma PaperGames.io
 * e a interação com o botão "Play vs Robot".
 */
public class UserStory9Page {

    public static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final long USER_PACE_MS = 800L;

    @FindBy(xpath = "//app-juicy-button[2]/button")
    private ElementsCollection playVsRobotButtons;

    @FindBy(css = "mat-dialog-container, [role='dialog'], app-game, app-room, app-battleship-game")
    private ElementsCollection modalOrGameContainers;

    @FindBy(css = ".fc-dialog-overlay, .fc-consent-root")
    private SelenideElement cookieOverlay;

    /**
     * Abre a página principal do Battleship em PaperGames.io e fecha defensivamente
     * eventuais banners de consentimento de cookies.
     *
     * @return a própria instância de {@link UserStory9Page} para encadeamento fluente
     */
    public UserStory9Page openMainPage() {
        open(BASE_URL);
        dismissCookieBannerIfPresent(Duration.ofSeconds(5));
        getVisiblePlayVsRobotButton().shouldBe(visible, enabled);
        sleep(USER_PACE_MS);
        return this;
    }

    /**
     * Verifica se o botão "Play vs Robot" está visível na página principal.
     *
     * @return {@code true} se o botão estiver visível; {@code false} caso contrário
     */
    public boolean isPlayVsRobotButtonVisible() {
        return getVisiblePlayVsRobotButton().shouldBe(visible).isDisplayed();
    }

    /**
     * Clica no botão "Play vs Robot" para iniciar uma partida contra o computador.
     *
     * @return a própria instância de {@link UserStory9Page}
     */
    public UserStory9Page clickPlayVsRobot() {
        dismissCookieBannerIfPresent(Duration.ofMillis(500));
        getVisiblePlayVsRobotButton().scrollIntoView("{block: 'center'}").shouldBe(visible, enabled).click();
        if (!waitForPlayVsRobotFlow(Duration.ofSeconds(4))) {
            dismissCookieBannerIfPresent(Duration.ofMillis(500));
            if (!playVsRobotButtons.filter(visible).isEmpty()) {
                getVisiblePlayVsRobotButton().click();
            }
        }
        sleep(USER_PACE_MS);
        return this;
    }

    /**
     * Verifica se o clique em "Play vs Robot" despoletou a transição esperada
     * (alteração de URL para a sala de jogo ou abertura de modal/componente de partida).
     *
     * @return {@code true} se o fluxo de jogo contra o robot foi iniciado
     */
    public boolean hasInitiatedPlayVsRobotFlow() {
        return waitForPlayVsRobotFlow(Duration.ofSeconds(15));
    }

    /**
     * Obtém o URL atual no navegador.
     *
     * @return string com o URL atual
     */
    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }

    /**
     * Obtém o título atual da página no navegador.
     *
     * @return string com o título da página
     */
    public String getPageTitle() {
        return title();
    }

    private SelenideElement getVisiblePlayVsRobotButton() {
        return playVsRobotButtons.filter(visible).first();
    }

    private boolean waitForPlayVsRobotFlow(Duration timeout) {
        try {
            Wait().withTimeout(timeout).until(driver -> {
                String currentUrl = driver.getCurrentUrl();
                if (currentUrl != null
                        && !currentUrl.equals(BASE_URL)
                        && !currentUrl.equals(BASE_URL + "/")
                        && !currentUrl.contains("#google_vignette")) {
                    return true;
                }
                return !modalOrGameContainers.filter(visible).isEmpty();
            });
            return true;
        } catch (Throwable e) {
            return false;
        }
    }

    private void dismissCookieBannerIfPresent(Duration timeout) {
        ElementsCollection consentButtons = $$(
                "button.fc-cta-consent, button[aria-label='Consent'], #onetrust-accept-btn-handler");
        try {
            SelenideElement btn = consentButtons.filter(visible).first();
            btn.shouldBe(visible, timeout).click();
            cookieOverlay.should(disappear, Duration.ofSeconds(3));
        } catch (Throwable ignored) {
            // Nenhum banner de cookies visível.
        }
    }
}
