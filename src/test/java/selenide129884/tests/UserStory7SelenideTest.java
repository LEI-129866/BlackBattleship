package selenide129884.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import selenide129884.pages.UserStory7Page;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de testes de aceitação (Selenide) para a User Story 7.
 */
@Feature("Modos de Jogo e Partidas")
public class UserStory7SelenideTest {

    private UserStory7Page userStory7Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory7Page = new UserStory7Page();
    }

    @Test
    @Story("User Story 7 - Convite Privado")
    @Description("Valida a abertura da página de Battleship e a opção de criar sala privada para jogar com um amigo.")
    public void testGeneratePrivateInvite() {
        userStory7Page.openBattleshipPage()
                .clickPlayWithFriend()
                .verifyGameAreaIsVisible();
    }
}
