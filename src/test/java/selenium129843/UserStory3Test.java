package selenium129843;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import selenium129843.UserStory3;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para validar o cenário UserStoryTest3 (Definir o Nickname),
 * utilizando o padrão de desenho Page Object Model.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 userStory3Page;

    /**
     * Configura o ambiente de teste antes de cada execução, inicializando o ChromeDriver
     * e instanciando a classe Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        userStory3Page = new UserStory3(driver);
    }

    /**
     * Testa o fluxo completo de definição e aprovação de um nickname de jogador.
     * Inclui pausas para simular o comportamento visual de um utilizador humano.
     *
     * @throws InterruptedException Caso a pausa de execução seja interrompida.
     */
    @Test
    public void testSetNickname() throws InterruptedException {
        // 1. Abrir o site
        userStory3Page.openPage();
        Thread.sleep(1500);

        // 2. Selecionar a opção de jogo
        userStory3Page.selectGameOption();
        Thread.sleep(1500);

        // 3. Definir o Nickname
        userStory3Page.enterNickname("Peuga");
        Thread.sleep(1000);

        // 4. Aprovar o Nickname
        userStory3Page.confirmNickname();
        Thread.sleep(1500);

        // 5. Validar que o diálogo de registo foi concluído e fechado
        assertTrue(userStory3Page.isNicknameConfirmed(), "O nickname deveria ter sido aprovado e o diálogo fechado.");
    }

    /**
     * Encerra a sessão do navegador após a conclusão de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
