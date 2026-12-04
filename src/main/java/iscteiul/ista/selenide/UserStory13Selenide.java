package iscteiul.ista.selenide;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.Selenide.webdriver;

/**
 * Page Object Class (versão Selenide) correspondente à User Story 13:
 * Permite aceder à secção de criação de torneios, preencher os dados e validar a modal resultante.
 */
public class UserStory13Selenide {

    private final SelenideElement cookieConsentButton = $(".fc-cta-consent, .fc-data-preferences-accept-all");
    private final SelenideElement createTournamentNavOption = $x("//a[contains(@href, 'create-tournament') or contains(@href, 'tournament')]");
    private final ElementsCollection tournamentNameInputs = $$("input");
    private final SelenideElement createAndShareButton = $x("//button[contains(., 'Create and share')]");
    private final SelenideElement signUpDialogContainer = $("app-sign-up-dialog, mat-dialog-container");
    private final SelenideElement closeDialogButton = $(".dialog-close button, .dialog-close .mat-mdc-button-touch-target");

    public void openHomePage() {
        Configuration.browserSize = "1800x1130";
        Configuration.timeout = 15000;
        open("https://papergames.io/en/");
        acceptCookiesIfPresent();
    }

    public void acceptCookiesIfPresent() {
        if (cookieConsentButton.exists() && cookieConsentButton.is(Condition.visible, Duration.ofSeconds(3))) {
            cookieConsentButton.click();
        }
    }

    public void navigateToCreateTournament() {
        createTournamentNavOption.should(Condition.exist);
        executeJavaScript("arguments[0].click();", createTournamentNavOption);
    }

    public void clickCreateAndShareTournament() {
        webdriver().shouldHave(urlContaining("create-tournament"));

        tournamentNameInputs.shouldBe(CollectionCondition.sizeGreaterThan(0));
        SelenideElement activeInput = tournamentNameInputs.filterBy(Condition.visible).filterBy(Condition.enabled).first();
        activeInput.setValue("Torneio129866");

        createAndShareButton.scrollIntoView("{block: 'center'}").shouldBe(Condition.enabled).click();
    }

    public boolean isSignUpModalDisplayed() {
        return signUpDialogContainer.is(Condition.visible);
    }

    public void closeSignUpModal() {
        closeDialogButton.shouldBe(Condition.visible).click();
    }
}