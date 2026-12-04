package suite131589.pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class (Selenide) responsável pelas interações nas páginas de planos de subscrição
 * Plus e Gruppo da plataforma Papergames (User Story 16).
 *
 * @author 131589
 */
public class UserStory16Page {

    private static final String PLUS_URL = "https://papergames.io/en/pricing/plus";
    private static final String GRUPPO_URL = "https://papergames.io/en/pricing/gruppo";

    private final SelenideElement plusHeader = $(".h2");
    private final SelenideElement gruppoHeader = $(".text-center > .h2");
    private final SelenideElement consentBtn = $("button.fc-cta-consent, button[aria-label='Consent']");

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
     * Acede à página de subscrição do plano Plus.
     */
    public void abrirPaginaPlanoPlus() {
        open(PLUS_URL);
        aceitarCookiesSeVisivel();
        sleep(1000);
    }

    /**
     * Valida que os detalhes e benefícios do plano Plus estão visíveis na página.
     */
    public void verificarPlanoPlusVisivel() {
        plusHeader.shouldBe(visible, Duration.ofSeconds(10));
        sleep(1000);
    }

    /**
     * Acede à página de subscrição do plano Gruppo.
     */
    public void abrirPaginaPlanoGruppo() {
        open(GRUPPO_URL);
        aceitarCookiesSeVisivel();
        sleep(1000);
    }

    /**
     * Valida que os detalhes e benefícios do plano Gruppo estão visíveis na página.
     */
    public void verificarPlanoGruppoVisivel() {
        gruppoHeader.shouldBe(visible, Duration.ofSeconds(10));
        sleep(1000);
    }
}