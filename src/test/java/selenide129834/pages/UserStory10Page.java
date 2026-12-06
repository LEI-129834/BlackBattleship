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
 * {@code UserStoryTest10} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Encapsula a abertura da página principal do Battleship em PaperGames.io e a navegação
 * para a secção "My tournaments".
 */
public class UserStory10Page {

    public static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final String MY_TOURNAMENTS_PATH = "/en/t/my-tournaments";
    private static final long USER_PACE_MS = 800L;

    @FindBy(css = "a[href*='/en/t/my-tournaments']")
    private ElementsCollection myTournamentsLinks;

    @FindBy(css = "app-juicy-button")
    private ElementsCollection battleshipActionButtons;

    @FindBy(xpath = "//h1[contains(normalize-space(.), 'My tournaments')]")
    private ElementsCollection myTournamentsHeadings;

    @FindBy(xpath = "//*[contains(normalize-space(.), 'You are not authenticated')]")
    private ElementsCollection unauthenticatedNotices;

    @FindBy(css = ".fc-dialog-overlay, .fc-consent-root")
    private SelenideElement cookieOverlay;

    /**
     * Abre a página principal do Battleship em PaperGames.io e fecha defensivamente
     * eventuais banners de cookies.
     *
     * @return a própria instância de {@link UserStory10Page}
     */
    public UserStory10Page openMainPage() {
        open(BASE_URL);
        dismissCookieBannerIfPresent(Duration.ofSeconds(5));
        getVisibleMyTournamentsLink().shouldBe(visible, enabled);
        sleep(USER_PACE_MS);
        return this;
    }

    /**
     * Verifica se a ligação "My tournaments" está visível na barra de navegação.
     *
     * @return {@code true} se a ligação estiver visível; {@code false} caso contrário
     */
    public boolean isMyTournamentsLinkVisible() {
        return getVisibleMyTournamentsLink().shouldBe(visible).isDisplayed();
    }

    /**
     * Verifica se o lobby principal do Battleship (botões de ação do jogo) está visível.
     *
     * @return {@code true} se os botões principais do lobby estiverem visíveis
     */
    public boolean isBattleshipLobbyVisible() {
        return !battleshipActionButtons.filter(visible).isEmpty();
    }

    /**
     * Clica na opção "My tournaments" na navegação e aguarda o carregamento da secção.
     *
     * @return a própria instância de {@link UserStory10Page}
     */
    public UserStory10Page clickMyTournaments() {
        dismissCookieBannerIfPresent(Duration.ofMillis(500));
        getVisibleMyTournamentsLink().scrollIntoView("{block: 'center'}").shouldBe(visible, enabled).click();
        if (!waitForMyTournamentsSection(Duration.ofSeconds(4))) {
            dismissCookieBannerIfPresent(Duration.ofMillis(500));
            if (!isMyTournamentsSectionLoaded() && !myTournamentsLinks.filter(visible).isEmpty()) {
                getVisibleMyTournamentsLink().click();
            }
            Wait().withTimeout(Duration.ofSeconds(12)).until(d -> isMyTournamentsSectionLoaded());
        }
        sleep(USER_PACE_MS);
        return this;
    }

    /**
     * Verifica se a secção "My tournaments" foi carregada (através do URL, cabeçalho da página
     * ou aviso de utilizador não autenticado).
     *
     * @return {@code true} se a navegação para "My tournaments" tiver ocorrido com sucesso
     */
    public boolean isMyTournamentsSectionLoaded() {
        String currentUrl = getCurrentUrl();
        boolean urlMatches = currentUrl != null && currentUrl.contains(MY_TOURNAMENTS_PATH);
        boolean headingVisible = !myTournamentsHeadings.filter(visible).isEmpty();
        boolean authNoticeVisible = !unauthenticatedNotices.filter(visible).isEmpty();
        return urlMatches || headingVisible || authNoticeVisible;
    }

    /**
     * Obtém o URL atual no navegador.
     *
     * @return string com o URL atual
     */
    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }

    private SelenideElement getVisibleMyTournamentsLink() {
        return myTournamentsLinks.filter(visible).first();
    }

    private boolean waitForMyTournamentsSection(Duration timeout) {
        try {
            Wait().withTimeout(timeout).until(d -> isMyTournamentsSectionLoaded());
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
