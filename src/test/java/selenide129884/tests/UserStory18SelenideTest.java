package selenide129884.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import selenide129884.pages.UserStory18Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de testes de aceitação (Selenide) para a User Story 18.
 */
@Feature("Plataforma e Atualizações")
public class UserStory18SelenideTest {

    private UserStory18Page userStory18Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory18Page = new UserStory18Page();
    }

    @Test
    @Story("User Story 18 - Changelog")
    @Description("Valida o acesso ao registo de atualizações e a visibilidade do conteúdo.")
    public void testViewChangelog() {
        userStory18Page.openChangelog()
                .verifyChangelogDisplayed();
    }
}