package selenide;

import com.codeborne.selenide.SelenideElement;
import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class em Selenide para o cenário {@code UserStoryTest5}.
 * <p>
 * Encapsula os seletores semânticos e as operações para iniciar uma partida
 * de Batalha Naval contra o robô.
 * </p>
 */
public class UserStory5Selenide {

    private final SelenideElement cookieConsentButton = $(".fc-cta-consent");
    private final SelenideElement cookieOverlay = $(".fc-dialog-overlay");
    private final SelenideElement battleshipGameCard = $("img[alt='Batalha Naval']");
    private final SelenideElement playAgainstRobotButton = $x("//button[contains(., 'robô') or contains(., 'computador')]");
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement confirmNicknameButton = $(".p-3 > .btn");
    private final SelenideElement playerShipsHeader = $x("//*[normalize-space(text())='Seus navios']");

    /**
     * Abre a página inicial do Papergames ({@code /pt-br/}) e fecha o diálogo
     * de consentimento de cookies caso seja apresentado.
     */
    public void openHomePage() {
        open("/pt-br/");
        acceptCookiesIfPresent();
        sleep(1000);
    }

    /**
     * Seleciona o jogo Battleship (Batalha Naval) no catálogo da página inicial.
     */
    public void selectBattleshipGame() {
        battleshipGameCard.shouldBe(visible).click();
        sleep(1500);
    }

    /**
     * Inicia uma partida contra o robô e preenche o apelido de visitante
     * caso seja solicitado numa sessão limpa.
     *
     * @param nickname nome de jogador a utilizar
     */
    public void startGameAgainstRobot(String nickname) {
        playAgainstRobotButton.shouldBe(visible).click();
        sleep(1200);
        enterNicknameIfPrompted(nickname);
    }

    /**
     * Desloca a visualização para o tabuleiro do jogador e valida o cabeçalho
     * da secção de posicionamento dos navios.
     *
     * @param expectedHeader texto esperado no cabeçalho do tabuleiro
     */
    public void verifyPlayerShipsHeader(String expectedHeader) {
        playerShipsHeader.shouldBe(visible)
                .scrollIntoView("{behavior: 'smooth', block: 'center'}");
        sleep(2000);
        playerShipsHeader.shouldHave(exactText(expectedHeader));
    }

    private void acceptCookiesIfPresent() {
        try {
            cookieConsentButton.shouldBe(visible, Duration.ofSeconds(5));
            sleep(800);
            cookieConsentButton.click();
            cookieOverlay.should(disappear, Duration.ofSeconds(5));
        } catch (Throwable ignored) {
            // O diálogo de cookies não surgiu ou já foi aceite nesta sessão
        }
    }

    private void enterNicknameIfPrompted(String nickname) {
        try {
            nicknameInput.shouldBe(visible, Duration.ofSeconds(3)).click();
            sleep(800);
            nicknameInput.setValue(nickname);
            sleep(1000);
            if (confirmNicknameButton.isDisplayed()) {
                confirmNicknameButton.click();
            } else {
                nicknameInput.pressEnter();
            }
            sleep(1500);
        } catch (Throwable ignored) {
            // O perfil de visitante já está ativo na sessão
        }
    }
}