package iscteiul.ista.selenide;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class (versão Selenide) correspondente à User Story 15:
 * Permite aceder à loja virtual e navegar até à secção de moedas virtuais (Virtual Coins).
 */
public class UserStory15Selenide {

    private final SelenideElement cookieConsentButton = $(".fc-cta-consent, .fc-data-preferences-accept-all");
    private final SelenideElement shopNavLink = $x("//a[contains(@href, '/en/shop')]");
    private final SelenideElement coinsSectionLink = $x("//a[contains(@href, '/en/shop/virtual-coins')]");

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

    public void navigateToShop() {
        shopNavLink.shouldBe(Condition.visible).click();
    }

    public void selectVirtualCoinsSection() {
        coinsSectionLink.shouldBe(Condition.visible).click();
    }

    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }
}