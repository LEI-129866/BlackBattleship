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
 * Page Object Class (Selenide) responsável pelas interações na página de histórico de partidas
 * de Batalha Naval (User Story 3).
 *
 * @author 131589
 */
public class UserStory3Page {

    private static final String HOME_URL = "https://papergames.io/en/battleship";
    private static final String MATCH_HISTORY_URL = "https://papergames.io/en/match-history?gameType=Battleships";

    private final SelenideElement playVsRobotBtn = $(".w-100:nth-child(2) > .btn > .front");
    private final SelenideElement consentBtn = $("button.fc-cta-consent, button[aria-label='Consent']");
    private final SelenideElement pageHeading = $("h1, h2, .mb-0");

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
     * Inicia uma sessão de visitante preenchendo o nickname no modal "Who are you?"
     * e acede de seguida à página do histórico de partidas de Batalha Naval.
     */
    public void abrirPaginaHistorico() {
        open(HOME_URL);
        aceitarCookiesSeVisivel();
        sleep(1000);

        try {
            playVsRobotBtn.shouldBe(clickable, Duration.ofSeconds(15)).click();
            sleep(1500);

            SelenideElement visibleNicknameInput = $$("input[placeholder='Nickname']").findBy(visible);
            if (visibleNicknameInput.exists()) {
                visibleNicknameInput.setValue("mambogamer13");
                sleep(800);

                SelenideElement visibleContinueBtn = $$x("//button[contains(.,'Continue')]")
                        .findBy(visible)
                        .shouldBe(clickable, Duration.ofSeconds(15));
                visibleContinueBtn.click();
                sleep(1500);
            }
        } catch (Exception ignored) {
            // Sessão de visitante já se encontra ativa
        }

        open(MATCH_HISTORY_URL);
        sleep(1500);
    }

    /**
     * Valida que o elemento principal da página de histórico está presente e visível.
     */
    public void verificarElementoHistoricoPresente() {
        pageHeading.shouldBe(visible, Duration.ofSeconds(15));
        sleep(1000);
    }
}