package suite131589.pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class (Selenide) responsável pelas interações na página de partida de Batalha Naval,
 * definição de nickname no modal de visitante e validação do tabuleiro de navios (User Story 8).
 *
 * @author 131589
 */
public class UserStory8Page {

    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    private final SelenideElement playVsRobotButton = $(".w-100:nth-child(2) > .btn > .front");
    private final SelenideElement consentBtn = $("button.fc-cta-consent, button[aria-label='Consent']");
    private final SelenideElement gameBoard = $("app-board, .board, table");

    /**
     * Aceita o aviso de consentimento de cookies (RGPD) caso esteja visível no ecrã.
     */
    private void aceitarCookiesSeVisivel() {
        try {
            consentBtn.shouldBe(visible, Duration.ofSeconds(8))
                    .shouldBe(clickable)
                    .click();
            sleep(800);
        } catch (Throwable ignored) {
            // O pop-up de consentimento não apareceu dentro do tempo limite
        }
    }

    /**
     * Acede à página principal do jogo Battleship.
     */
    public void abrirPaginaBattleship() {
        open(BATTLESHIP_URL);
        aceitarCookiesSeVisivel();
        sleep(1000);
    }

    /**
     * Clica no botão para jogar contra o robot, localiza o campo de nickname visível
     * no modal "Who are you?" (caso apareça), preenche o nome, clica em "Continue" e aguarda o início da partida.
     */
    public void iniciarPartidaContraRobot() {
        playVsRobotButton.shouldBe(clickable, Duration.ofSeconds(20)).click();
        sleep(1500);

        SelenideElement visibleNicknameInput = $$("input[placeholder='Nickname']").findBy(visible);
        if (visibleNicknameInput.exists()) {
            visibleNicknameInput.setValue("mambogamer13");
            sleep(1000);

            SelenideElement visibleContinueBtn = $$x("//button[contains(.,'Continue')]")
                    .findBy(visible)
                    .shouldBe(clickable, Duration.ofSeconds(20));
            visibleContinueBtn.click();
        }
        sleep(3000);
    }

    /**
     * Valida que o tabuleiro com os navios posicionados do jogador está presente e visível.
     */
    public void verificarTabuleiroNaviosPresente() {
        gameBoard.shouldBe(visible, Duration.ofSeconds(20));
        sleep(1000);
    }
}