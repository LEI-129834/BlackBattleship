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
 * Page Object Class (Selenide) da User Story 8: "Consultar Perguntas Frequentes (FAQ)".
 */
public class UserStory8Page {

    public static final String URL = "https://papergames.io/en/battleship";
    private static final long PAUSE_MS = 600;

    private final SelenideElement consentButton = $(".fc-cta-consent > .fc-button-label");
    private final SelenideElement pageTitle = $("h1");

    private final SelenideElement faqHeading =
            $(By.xpath("//h2[normalize-space()='Frequently asked questions']"));
    private final SelenideElement firstQuestion =
            $(By.xpath("//h3[normalize-space()='How do you win at Battleship?']"));
    private final SelenideElement firstAnswer =
            $(By.xpath("//h3[normalize-space()='How do you win at Battleship?']/following-sibling::p[1]"));
    private final SelenideElement lastQuestion =
            $(By.xpath("//h3[normalize-space()='Is Battleship free on papergames.io?']"));
    private final SelenideElement lastAnswer =
            $(By.xpath("//h3[normalize-space()='Is Battleship free on papergames.io?']/following-sibling::p[1]"));

    /**
     * Abre a página inicial do jogo e aceita o aviso de cookies.
     *
     * @return a própria instância da página
     */
    public UserStory8Page openPage() {
        open(URL);
        pageTitle.shouldBe(visible);
        acceptCookiesIfShown(6);
        sleep(PAUSE_MS);
        return this;
    }

    /**
     * Faz scroll até à secção FAQ e devolve o texto do cabeçalho.
     *
     * @return o título da secção FAQ
     */
    public String scrollToFaqAndGetHeading() {
        faqHeading.scrollIntoView("{block: 'center'}").shouldBe(visible);
        sleep(PAUSE_MS);
        return faqHeading.getText().trim();
    }

    /**
     * Verifica se a primeira pergunta está presente.
     *
     * @return {@code true} se existir
     */
    public boolean isFirstQuestionPresent() {
        return firstQuestion.exists();
    }

    /**
     * Verifica se a resposta da primeira pergunta está presente.
     *
     * @return {@code true} se existir
     */
    public boolean isFirstAnswerPresent() {
        return firstAnswer.exists();
    }

    /**
     * Verifica se a última pergunta está presente.
     *
     * @return {@code true} se existir
     */
    public boolean isLastQuestionPresent() {
        return lastQuestion.exists();
    }

    /**
     * Verifica se a resposta da última pergunta está presente.
     *
     * @return {@code true} se existir
     */
    public boolean isLastAnswerPresent() {
        return lastAnswer.exists();
    }

    private void acceptCookiesIfShown(int seconds) {
        try {
            consentButton.shouldBe(interactable, Duration.ofSeconds(seconds)).click();
            consentButton.should(Condition.disappear);
        } catch (Throwable ignored) {
        }
    }
}