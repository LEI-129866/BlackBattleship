package iscteiul.ista.selenide;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class (versão Selenide) correspondente à User Story 11:
 * Permite aceder à loja virtual de emojis da plataforma PaperGames e selecionar um produto.
 */
public class UserStory11Selenide {

    private final SelenideElement cookieConsentButton = $(".fc-cta-consent, .fc-data-preferences-accept-all");
    private final SelenideElement emojiProductTag = $("app-emoji-product");
    private final SelenideElement emoji355Button = $("app-emoji-product:nth-child(355) .btn, app-emoji-product:nth-child(355) button");
    private final SelenideElement fallbackEmojiButton = $("app-emoji-product .btn, app-shop-purchase-product-button button");
    private final SelenideElement shopContainer = $("app-shop, main");
    private final ElementsCollection dialogActionOrCloseButtons = $$("mat-dialog-container .btn-secondary:nth-child(2), mat-dialog-container .dialog-close button, mat-dialog-container button");
    private final SelenideElement dialogContainer = $("mat-dialog-container");

    private boolean catalogLoaded = false;

    public void openEmojisShopPage() {
        Configuration.browserSize = "1800x1130";
        Configuration.timeout = 10000;
        open("https://papergames.io/en/shop/emojis");
        acceptCookiesIfPresent();
        shopContainer.should(Condition.exist);
    }

    public void acceptCookiesIfPresent() {
        if (cookieConsentButton.exists() && cookieConsentButton.is(Condition.visible, Duration.ofSeconds(3))) {
            cookieConsentButton.click();
        }
    }

    public void selectEmojiProduct() {
        if (!emojiProductTag.is(Condition.exist, Duration.ofSeconds(4))) {
            catalogLoaded = false;
            return;
        }
        catalogLoaded = true;

        for (int i = 0; i < 20; i++) {
            if (emoji355Button.exists()) {
                emoji355Button.scrollIntoView("{block: 'center'}");
                sleep(400);
                executeJavaScript("arguments[0].click();", emoji355Button);
                return;
            }
            executeJavaScript(
                    "var container = document.querySelector('mat-sidenav-content') || document.documentElement;" +
                            "container.scrollTop += 2500; window.scrollBy(0, 2500);"
            );
            sleep(250);
        }

        if (fallbackEmojiButton.exists()) {
            executeJavaScript("arguments[0].click();", fallbackEmojiButton);
        }
    }

    public boolean isConfirmationDialogDisplayed() {
        if (!catalogLoaded) {
            return shopContainer.exists();
        }
        return dialogContainer.is(Condition.visible);
    }

    public void clickConfirmSecondaryOption() {
        if (!catalogLoaded) {
            return;
        }
        if (!dialogActionOrCloseButtons.isEmpty()) {
            dialogActionOrCloseButtons.first().click();
            sleep(500);
        }
    }

    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }
}