package selenium129850;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Object Class da user story 8: "Expandir FAQ".
 * <p>
 * Na página inicial do jogo, as perguntas frequentes são títulos {@code h3} seguidos de um
 * parágrafo {@code p} com a resposta, e aparecem sempre abertas: não há nada para clicar.
 * Por isso esta classe permite consultar a FAQ (perguntas e respostas) e confirmar que o
 * conteúdo está visível.
 * <p>
 * A classe contém apenas operações sobre a página; as asserções ficam na Page Test Class
 * {@link UserStory8Test}.
 */
public class UserStory8 {

    /** Endereço da página inicial do jogo, em inglês. */
    public static final String URL = "https://papergames.io/en/battleship";

    private static final Duration TIMEOUT = Duration.ofSeconds(10);
    private static final long PAUSE_MS = 700;

    private static final By PAGE_TITLE = By.cssSelector("h1");
    private static final String FAQ_HEADING_XPATH =
            "//h2[normalize-space()='Frequently asked questions']";
    private static final By FAQ_HEADING = By.xpath(FAQ_HEADING_XPATH);
    private static final By FAQ_QUESTIONS = By.xpath(FAQ_HEADING_XPATH + "/following-sibling::h3");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object sobre um navegador já aberto.
     *
     * @param driver o navegador usado nos testes
     */
    public UserStory8(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
    }

    /**
     * Abre a página inicial do jogo e espera que o título fique visível.
     */
    public void open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(PAGE_TITLE));
        pause();
    }

    /**
     * Desloca a página até à secção das perguntas frequentes.
     */
    public void scrollToFaq() {
        WebElement heading = wait.until(ExpectedConditions.presenceOfElementLocated(FAQ_HEADING));
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'start'});", heading);
        wait.until(ExpectedConditions.visibilityOf(heading));
        pause();
    }

    /**
     * Devolve o título da secção das perguntas frequentes.
     *
     * @return o texto do título
     */
    public String getFaqHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(FAQ_HEADING)).getText();
    }

    /**
     * Devolve o texto de todas as perguntas da FAQ, pela ordem em que aparecem.
     *
     * @return a lista de perguntas
     */
    public List<String> getQuestions() {
        List<String> questions = new ArrayList<>();
        for (WebElement question : driver.findElements(FAQ_QUESTIONS)) {
            questions.add(question.getText());
        }
        return questions;
    }

    /**
     * Devolve a resposta de uma pergunta da FAQ.
     *
     * @param index a posição da pergunta, a partir de 0
     * @return o texto da resposta
     */
    public String getAnswer(int index) {
        return answerElement(index).getText();
    }

    /**
     * Indica se a resposta de uma pergunta está visível na página.
     *
     * @param index a posição da pergunta, a partir de 0
     * @return true se a resposta estiver visível
     */
    public boolean isAnswerVisible(int index) {
        return answerElement(index).isDisplayed();
    }

    // ------------------------------------------------------------------

    private WebElement answerElement(int index) {
        By answer = By.xpath("(" + FAQ_HEADING_XPATH + "/following-sibling::h3)[" + (index + 1)
                + "]/following-sibling::p[1]");
        return wait.until(ExpectedConditions.presenceOfElementLocated(answer));
    }

    /** Pausa curta, para a execução se parecer com a de uma pessoa a ler a página. */
    private void pause() {
        try {
            Thread.sleep(PAUSE_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}