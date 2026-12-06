package selenide129834.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class em Selenide (com Page Factory {@code @FindBy}) correspondente ao cenário
 * {@code UserStoryTest11} do ficheiro {@code TestSuite_129834.side}.
 * <p>
 * Encapsula a abertura da página principal do Battleship em PaperGames.io, o acesso ao modal
 * de Definições, a desativação do Som, a alternância do Dark Mode e o encerramento do modal no botão "X".
 */
public class UserStory11Page {

    public static final String BASE_URL = "https://papergames.io/en/battleship";
    private static final long USER_PACE_MS = 800L;

    @FindBy(css = "app-settings-menu button")
    private ElementsCollection settingsButtons;

    @FindBy(css = "app-settings-dialog")
    private SelenideElement settingsDialog;

    @FindBy(css = "#settings-sound-button")
    private SelenideElement soundToggleButton;

    @FindBy(css = "#settings-dark-mode-button")
    private SelenideElement darkModeToggleButton;

    @FindBy(xpath = "//app-settings-dialog//header//button")
    private SelenideElement closeSettingsButton;

    @FindBy(css = ".fc-dialog-overlay, .fc-consent-root")
    private SelenideElement cookieOverlay;

    /**
     * Abre a página principal do Battleship em PaperGames.io e fecha defensivamente
     * eventuais banners de cookies.
     *
     * @return a própria instância de {@link UserStory11Page}
     */
    public UserStory11Page openMainPage() {
        open(BASE_URL);
        dismissCookieBannerIfPresent(Duration.ofSeconds(5));
        getVisibleSettingsButton().shouldBe(visible, enabled);
        sleep(USER_PACE_MS);
        return this;
    }

    /**
     * Abre o modal de Definições clicando no botão da roda dentada no cabeçalho.
     *
     * @return a própria instância de {@link UserStory11Page}
     */
    public UserStory11Page openSettings() {
        dismissCookieBannerIfPresent(Duration.ofMillis(500));
        getVisibleSettingsButton().scrollIntoView("{block: 'center'}").shouldBe(visible, enabled).click();
        settingsDialog.shouldBe(visible);
        soundToggleButton.shouldBe(visible, enabled);
        sleep(USER_PACE_MS);
        return this;
    }

    /**
     * Verifica se o modal de Definições está aberto e visível.
     *
     * @return {@code true} se o diálogo de definições estiver visível
     */
    public boolean isSettingsDialogOpen() {
        return settingsDialog.is(visible);
    }

    /**
     * Verifica se o modal de Definições está fechado (oculto ou removido do DOM).
     *
     * @return {@code true} se o diálogo de definições estiver fechado
     */
    public boolean isSettingsDialogClosed() {
        settingsDialog.shouldBe(hidden);
        return !settingsDialog.is(visible);
    }

    /**
     * Indica se o interruptor de Som está ativado através do atributo {@code aria-checked}.
     *
     * @return {@code true} se o som estiver ativado; {@code false} caso contrário
     */
    public boolean isSoundEnabled() {
        return "true".equalsIgnoreCase(soundToggleButton.shouldBe(visible).getAttribute("aria-checked"));
    }

    /**
     * Alterna o interruptor de Som nas definições e aguarda a atualização de {@code aria-checked}.
     *
     * @return a própria instância de {@link UserStory11Page}
     */
    public UserStory11Page toggleSound() {
        boolean before = isSoundEnabled();
        String expected = Boolean.toString(!before);
        soundToggleButton.scrollIntoView("{block: 'center'}").shouldBe(visible, enabled).click();
        soundToggleButton.shouldHave(attribute("aria-checked", expected));
        sleep(USER_PACE_MS);
        return this;
    }

    /**
     * Indica se o interruptor de Dark Mode está ativado através do atributo {@code aria-checked}.
     *
     * @return {@code true} se o Dark Mode estiver ativado; {@code false} caso contrário
     */
    public boolean isDarkModeEnabled() {
        return "true".equalsIgnoreCase(darkModeToggleButton.shouldBe(visible).getAttribute("aria-checked"));
    }

    /**
     * Alterna o interruptor de Dark Mode nas definições e aguarda a atualização de {@code aria-checked}.
     *
     * @return a própria instância de {@link UserStory11Page}
     */
    public UserStory11Page toggleDarkMode() {
        boolean before = isDarkModeEnabled();
        String expected = Boolean.toString(!before);
        darkModeToggleButton.scrollIntoView("{block: 'center'}").shouldBe(visible, enabled).click();
        darkModeToggleButton.shouldHave(attribute("aria-checked", expected));
        sleep(USER_PACE_MS);
        return this;
    }

    /**
     * Fecha o modal de Definições clicando no botão "X" no cabeçalho do diálogo.
     *
     * @return a própria instância de {@link UserStory11Page}
     */
    public UserStory11Page closeSettings() {
        closeSettingsButton.scrollIntoView("{block: 'center'}").shouldBe(visible, enabled).click();
        settingsDialog.shouldBe(hidden);
        sleep(USER_PACE_MS);
        return this;
    }

    private SelenideElement getVisibleSettingsButton() {
        return settingsButtons.filter(visible).first();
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
