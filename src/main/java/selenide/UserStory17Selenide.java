package selenide;

import com.codeborne.selenide.SelenideElement;
import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byLinkText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class em Selenide para o cenário {@code UserStoryTest17}.
 * <p>
 * Encapsula os seletores semânticos e as operações de navegação entre jogos
 * no catálogo da página inicial do Papergames.io.
 * </p>
 */
public class UserStory17Selenide {

    private final SelenideElement cookieConsentButton = $(".fc-cta-consent");
    private final SelenideElement cookieOverlay = $(".fc-dialog-overlay");
    private final SelenideElement battleshipGameCard = $("img[alt='Batalha Naval']");
    private final SelenideElement homeLink = $(byLinkText("Início"));
    private final SelenideElement ticTacToeGameCard = $("img[alt='Jogo da Velha']");
    private final SelenideElement gameHeading = $("h1.h3, h1");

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
     * Regressa ao catálogo de jogos da página inicial através da ligação "Início".
     */
    public void returnToHomeCatalog() {
        homeLink.shouldBe(visible).click();
        sleep(1500);
    }

    /**
     * Seleciona o Jogo da Velha (Tic Tac Toe) no catálogo da página inicial.
     */
    public void selectTicTacToeGame() {
        ticTacToeGameCard.shouldBe(visible).click();
        sleep(1500);
    }

    /**
     * Desloca a visualização para o título principal do jogo selecionado
     * e valida o texto apresentado.
     *
     * @param expectedHeading título esperado na página do jogo
     */
    public void verifySelectedGameHeading(String expectedHeading) {
        gameHeading.shouldBe(visible)
                .scrollIntoView("{behavior: 'smooth', block: 'center'}");
        sleep(2000);
        gameHeading.shouldHave(exactText(expectedHeading));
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
}