package selenide129884.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import selenide129884.pages.UserStory2Page;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de testes de aceitação (Selenide) para a User Story 2.
 */
@Feature("Loja Virtual")
public class UserStory2SelenideTest {

    private UserStory2Page userStory2Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory2Page = new UserStory2Page();
    }

    @Test
    @Story("User Story 2 - Loja de Avatares")
    @Description("Valida o acesso à loja virtual de avatares e a visibilidade do conteúdo principal.")
    public void testOpenAvatarsShop() {
        userStory2Page.openAvatarsShop()
                .verifyShopIsDisplayed();
    }
}
