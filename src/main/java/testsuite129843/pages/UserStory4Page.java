package testsuite129843.pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class com Selenide correspondente ao cenário UserStoryTest4 (Disparar o tiro simples).
 * Encapsula os elementos e as ações necessárias para iniciar uma partida contra o robot
 * e efetuar um disparo numa célula do tabuleiro adversário.
 */
public class UserStory4Page {

    /** URL base da aplicação web de Batalha Naval. */
    private static final String PAGE_URL = "https://papergames.io/en/battleship";

    /** Botão de aceitação de cookies (Google Funding Choices). */
    private final SelenideElement acceptCookiesButton = $x(
            "//button[contains(@class,'fc-cta-consent') or contains(.,'Consent') or contains(.,'Accept') or contains(.,'Agree')]"
    );

    /** Sobreposição modal do diálogo de cookies. */
    private final SelenideElement cookieOverlay = $(".fc-dialog-overlay");

    /** Botão para iniciar partida contra o robot. */
    private final SelenideElement playVsRobotButton = $(".w-100:nth-child(2) > .btn > .front");

    /** Campo de texto para introduzir o nickname de convidado. */
    private final SelenideElement nicknameInput = $(".input-xl");

    /** Botão para confirmar o nickname introduzido. */
    private final SelenideElement confirmNicknameButton = $(".p-3 > .btn");

    /** Botão de confirmação da disposição da frota para iniciar a batalha. */
    private final SelenideElement startBattleButton = $x(
            "//button[contains(@class,'btn-success') or .//*[contains(@class,'fa-check')]]"
    );

    /** Célula clicável do tabuleiro adversário. */
    private final SelenideElement opponentBoardCell = $("app-battleship-board td, .hover");

    /**
     * Abre a página principal do jogo Batalha Naval e fecha o aviso de cookies caso esteja visível.
     */
    public void openPage() {
        open(PAGE_URL);
        acceptCookiesIfPresent();
    }

    /**
     * Aceita e fecha o banner de consentimento de cookies caso apareça no ecrã.
     */
    public void acceptCookiesIfPresent() {
        try {
            acceptCookiesButton.shouldBe(visible, Duration.ofSeconds(4)).click();
            cookieOverlay.should(disappear);
        } catch (Throwable ignored) {
            // O banner de cookies não surgiu nesta execução ou já foi fechado
        }
    }

    /**
     * Seleciona o modo contra o robot e preenche o nickname caso o diálogo de convidado seja apresentado.
     *
     * @param nickname Nome de utilizador a utilizar na partida.
     */
    public void startGameAgainstRobot(String nickname) {
        acceptCookiesIfPresent();
        playVsRobotButton.shouldBe(visible).click();

        try {
            nicknameInput.shouldBe(visible, Duration.ofSeconds(4)).setValue(nickname);
            confirmNicknameButton.shouldBe(visible).click();
        } catch (Throwable ignored) {
            // O diálogo de nickname não apareceu; segue diretamente para a preparação da frota
        }
    }

    /**
     * Confirma a disposição da frota no ecrã de preparação, caso o botão de início esteja visível.
     */
    public void confirmFleetSetupIfPresent() {
        try {
            startBattleButton.shouldBe(visible, Duration.ofSeconds(6)).click();
        } catch (Throwable ignored) {
            // O botão de confirmação já não está presente ou a batalha iniciou automaticamente
        }
    }

    /**
     * Garante que nenhum diálogo de cookies bloqueia o ecrã e dispara um tiro simples no tabuleiro adversário.
     */
    public void fireSingleShot() {
        acceptCookiesIfPresent();
        opponentBoardCell.shouldBe(visible).click();
    }

    /**
     * Verifica que o tabuleiro adversário continua visível após o disparo.
     */
    public void verifyBoardIsVisible() {
        opponentBoardCell.shouldBe(visible);
    }
}