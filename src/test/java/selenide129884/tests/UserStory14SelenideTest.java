package selenide129884.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import selenide129884.pages.UserStory14Page;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de testes de aceitação (Selenide) para a User Story 14.
 */
@Feature("Torneios e Campeonatos")
public class UserStory14SelenideTest {

    private UserStory14Page userStory14Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory14Page = new UserStory14Page();
    }

    @Test
    @Story("User Story 14 - Consulta de Torneios")
    @Description("Valida o acesso à lista dos meus torneios e à página de um campeonato específico.")
    public void testViewTournaments() {
        userStory14Page.openMyTournaments()
                .verifyTournamentsDisplayed();

        userStory14Page.openSpecificTournament()
                .verifyTournamentsDisplayed();
    }
}