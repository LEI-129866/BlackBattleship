package battleship.suite129846.pages;

import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;

// page_url = https://papergames.io/pt-br/
/**
 * Page Object Class para a página inicial do Papergames ({@code /pt-br/}).
 * Utiliza Page Factory ({@code @FindBy}) para mapear os elementos do catálogo.
 */
public class PapergamesHomePage {

    public static final String URL = "https://papergames.io/pt-br/";

    @FindBy(css = ".fc-cta-consent")
    public SelenideElement cookieConsentButton;

    @FindBy(css = ".fc-dialog-overlay")
    public SelenideElement cookieOverlay;

    @FindBy(css = "img[alt='Batalha Naval']")
    public SelenideElement battleshipGameCard;

    @FindBy(css = "img[alt='Jogo da Velha']")
    public SelenideElement ticTacToeGameCard;

    /**
     * Aceita o diálogo de consentimento de cookies caso seja apresentado
     * e aguarda que a sobreposição desapareça.
     */
    public PapergamesHomePage acceptCookiesIfPresent() {
        try {
            cookieConsentButton.shouldBe(visible, Duration.ofSeconds(5))
                    .shouldBe(enabled)
                    .click();
            cookieOverlay.should(disappear);
            sleep(1000);
        } catch (AssertionError ignored) {
            // O diálogo de cookies não foi apresentado nesta sessão
        }
        return this;
    }

    /**
     * Seleciona o jogo Batalha Naval no catálogo e devolve a respetiva página-objeto.
     */
    public BattleshipPage selectBattleshipGame() {
        try {
            battleshipGameCard.shouldBe(visible).click();
        } catch (AssertionError e) {
            acceptCookiesIfPresent();
            battleshipGameCard.shouldBe(visible).click();
        }
        sleep(1500);
        return page(BattleshipPage.class);
    }

    /**
     * Seleciona o Jogo da Velha no catálogo e devolve a respetiva página-objeto.
     */
    public TicTacToePage selectTicTacToeGame() {
        ticTacToeGameCard.shouldBe(visible).click();
        sleep(1500);
        return page(TicTacToePage.class);
    }
}