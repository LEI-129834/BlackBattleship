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

/**
 * Page Object Class em Selenide (com Page Factory {@code @FindBy}) correspondente ao cenário
 * {@code UserStoryTest12} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Encapsula a abertura da página principal do Battleship em PaperGames.io, o clique na opção "Home"
 * para aceder ao catálogo de jogos e a seleção do jogo "Tic Tac Toe".
 */
public class UserStory12Page {

    public static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String HOME_URL = "https://papergames.io/en/";
    private static final String TIC_TAC_TOE_PATH = "tic-tac-toe";
    private static final long USER_PACE_MS = 800L;

    @FindBy(linkText = "Home")
    private ElementsCollection homeLinks;

    @FindBy(xpath = "//a[.//img[@alt='Tic Tac Toe']]")
    private ElementsCollection ticTacToeLinks;

    @FindBy(css = ".fc-dialog-overlay, .fc-consent-root")
    private SelenideElement cookieOverlay;

    /**
     * Abre a página principal do Battleship em PaperGames.io e fecha defensivamente
     * eventuais banners de cookies.
     *
     * @return a própria instância de {@link UserStory12Page}
     */
    public UserStory12Page openMainPage() {
        open(BASE_URL);
        dismissCookieBannerIfPresent(Duration.ofSeconds(5));
        getVisibleHomeLink().shouldBe(visible, enabled);
        sleep(USER_PACE_MS);
        return this;
    }

    /**
     * Clica na opção "Home" na navegação lateral para aceder ao menu de jogos.
     *
     * @return a própria instância de {@link UserStory12Page}
     */
    public UserStory12Page clickHome() {
        dismissCookieBannerIfPresent(Duration.ofMillis(500));
        getVisibleHomeLink().scrollIntoView("{block: 'center'}").shouldBe(visible, enabled).click();
        if (!waitForTicTacToeVisible(Duration.ofSeconds(4))) {
            if (getCurrentUrl().contains("#google_vignette")) {
                open(HOME_URL);
            }
            dismissCookieBannerIfPresent(Duration.ofMillis(500));
            if (ticTacToeLinks.filter(visible).isEmpty() && !homeLinks.filter(visible).isEmpty()) {
                getVisibleHomeLink().click();
            }
        }
        getVisibleTicTacToeLink().shouldBe(visible, enabled);
        sleep(USER_PACE_MS);
        return this;
    }

    /**
     * Verifica se o cartão do jogo "Tic Tac Toe" está visível no catálogo de jogos.
     *
     * @return {@code true} se o cartão "Tic Tac Toe" estiver visível
     */
    public boolean isTicTacToeGameVisible() {
        return getVisibleTicTacToeLink().shouldBe(visible).isDisplayed();
    }

    /**
     * Clica no cartão do jogo "Tic Tac Toe" e aguarda a navegação para a respetiva página.
     *
     * @return a própria instância de {@link UserStory12Page}
     */
    public UserStory12Page clickTicTacToe() {
        dismissCookieBannerIfPresent(Duration.ofMillis(500));
        getVisibleTicTacToeLink().scrollIntoView("{block: 'center'}").shouldBe(visible, enabled).click();
        if (!waitForUrlContains(TIC_TAC_TOE_PATH, Duration.ofSeconds(4))) {
            if (getCurrentUrl().contains("#google_vignette")) {
                open(HOME_URL);
                getVisibleTicTacToeLink().shouldBe(visible, enabled).click();
            }
            Wait().withTimeout(Duration.ofSeconds(12))
                    .until(d -> d.getCurrentUrl() != null && d.getCurrentUrl().contains(TIC_TAC_TOE_PATH));
        }
        sleep(USER_PACE_MS);
        return this;
    }

    /**
     * Verifica se o navegador se encontra na página do jogo "Tic Tac Toe".
     *
     * @return {@code true} se o URL atual contiver {@code tic-tac-toe}
     */
    public boolean isOnTicTacToePage() {
        String currentUrl = getCurrentUrl();
        return currentUrl != null && currentUrl.contains(TIC_TAC_TOE_PATH);
    }

    /**
     * Obtém o URL atual no navegador.
     *
     * @return string com o URL atual
     */
    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }

    private SelenideElement getVisibleHomeLink() {
        return homeLinks.filter(visible).first();
    }

    private SelenideElement getVisibleTicTacToeLink() {
        return ticTacToeLinks.filter(visible).first();
    }

    private boolean waitForTicTacToeVisible(Duration timeout) {
        try {
            Wait().withTimeout(timeout).until(d -> !ticTacToeLinks.filter(visible).isEmpty());
            return true;
        } catch (Throwable e) {
            return false;
        }
    }

    private boolean waitForUrlContains(String fragment, Duration timeout) {
        try {
            Wait().withTimeout(timeout)
                    .until(d -> d.getCurrentUrl() != null && d.getCurrentUrl().contains(fragment));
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
