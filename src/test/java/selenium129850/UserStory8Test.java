package selenium129850;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da user story 8: "Expandir FAQ" (cenário UserStoryTest8).
 * <p>
 * A FAQ do jogo aparece já aberta, por isso o teste confirma que todas as perguntas têm
 * uma resposta visível. As operações sobre a página estão em {@link UserStory8}.
 */
class UserStory8Test {

    private WebDriver driver;
    private UserStory8 page;

    /** Abre o Chrome com o tamanho de janela usado na gravação. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1366, 768));
        page = new UserStory8(driver);
    }

    /** Fecha o navegador no fim de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US8: a FAQ mostra as sete perguntas")
    void faqShowsQuestions() {
        page.open();
        page.scrollToFaq();

        assertEquals("Frequently asked questions", page.getFaqHeading());
        List<String> questions = page.getQuestions();
        assertEquals(7, questions.size());
        assertEquals("How do you win at Battleship?", questions.get(0));
        assertEquals("Is Battleship free on papergames.io?", questions.get(questions.size() - 1));
    }

    @Test
    @DisplayName("US8: cada pergunta da FAQ tem uma resposta visível")
    void faqShowsAnswers() {
        page.open();
        page.scrollToFaq();

        int total = page.getQuestions().size();
        assertTrue(total > 0, "A FAQ devia ter perguntas");
        for (int i = 0; i < total; i++) {
            assertTrue(page.isAnswerVisible(i), "A resposta " + (i + 1) + " devia estar visível");
            assertFalse(page.getAnswer(i).isBlank(), "A resposta " + (i + 1) + " não devia estar vazia");
        }
        assertTrue(page.getAnswer(0).contains("fleet"), "A primeira resposta devia falar da frota");
    }
}