package selenide;

import com.codeborne.selenide.SelenideElement;
import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class em Selenide para o cenário {@code UserStoryTest6}.
 * <p>
 * Encapsula os seletores semânticos e as operações para validar e iniciar
 * uma partida online de Batalha Naval contra um adversário aleatório.
 * </p>
 */
public class UserStory6Selenide {

    private final SelenideElement cookieConsentButton = $(".fc-cta-consent");
    private final SelenideElement cookieOverlay = $(".fc-dialog-overlay");
    private final SelenideElement battleshipGameCard = $("img[alt='Batalha Naval']");
    private final SelenideElement randomPlayerOption = $x("//*[contains(normalize-space(text()), 'com jogador aleatório')]");
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement confirmNicknameButton = $(".p-3 > .btn");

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
     * Verifica o texto da opção de partida online contra jogador aleatório.
     *
     * @param expectedText texto esperado no botão
     */
    public void verifyRandomPlayerOption(String expectedText) {
        randomPlayerOption.shouldBe(visible).shouldHave(text(expectedText));
        sleep(1200);
    }

    /**
     * Inicia a procura por uma partida online contra adversário aleatório
     * e preenche o apelido caso seja solicitado.
     *
     * @param nickname nome de jogador a utilizar
     */
    public void startOnlineMatchAgainstRandomPlayer(String nickname) {
        randomPlayerOption.shouldBe(visible).click();
        sleep(1200);
        enterNicknameIfPrompted(nickname);
        sleep(2000);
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