package selenide129866.tests;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import selenide129866.pages.UserStory13Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@Feature("Torneios PaperGames")
@Story("User Story 13 - Criação de Torneios")
public class UserStory13SelenideTest {

    private UserStory13Selenide userStory13Page;

    @BeforeAll
    public static void setupAllure() {
        SelenideLogger.addListener("allure", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    public void setUp() {
        userStory13Page = new UserStory13Selenide();
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    @Description("Valida o fluxo de criação de torneio e a apresentação da modal de autenticação.")
    public void testCreateTournamentFlow() {
        userStory13Page.openHomePage();
        userStory13Page.navigateToCreateTournament();
        userStory13Page.clickCreateAndShareTournament();

        Assertions.assertTrue(userStory13Page.isSignUpModalDisplayed(),
                "A janela modal de autenticação deve surgir ao tentar criar um torneio sem sessão iniciada.");

        userStory13Page.closeSignUpModal();
    }
}