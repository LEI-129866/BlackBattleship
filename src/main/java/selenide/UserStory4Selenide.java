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
 * Page Object Class em Selenide para o cenário {@code UserStoryTest4}.
 * <p>
 * Encapsula os seletores semânticos e as ações para consultar as regras
 * da Batalha Naval na plataforma Papergames.io.
 * </p>
 */
public class UserStory4Selenide {

    private final SelenideElement cookieConsentButton = $(".fc-cta-consent");
    private final SelenideElement cookieOverlay = $(".fc-dialog-overlay");
    private final SelenideElement battleshipGameCard = $("img[alt='Batalha Naval']");
    private final SelenideElement rulesHeading = $x("//h2[contains(., 'Regras da Batalha Naval')]");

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
     * Desloca suavemente a página até à secção de regras da Batalha Naval
     * e valida o título apresentado.
     *
     * @param expectedTitle título esperado da secção de regras
     */
    public void verifyBattleshipRulesTitle(String expectedTitle) {
        rulesHeading.shouldBe(visible)
                .scrollIntoView("{behavior: 'smooth', block: 'center'}");
        sleep(2000);
        rulesHeading.shouldHave(text(expectedTitle));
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