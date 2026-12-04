package selenide;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Page Test Class em JUnit Jupiter + Selenide para o cenário {@code UserStoryTest17}.
 */
public class UserStory17SelenideTest {

    private final UserStory17Selenide userStory17Page = new UserStory17Selenide();

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "firefox";
        Configuration.baseUrl = "https://papergames.io";
        Configuration.browserSize = "1470x923";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true));
    }

    @Test
    public void testUserStory17() {
        userStory17Page.openHomePage();
        userStory17Page.selectBattleshipGame();
        userStory17Page.returnToHomeCatalog();
        userStory17Page.selectTicTacToeGame();
        userStory17Page.verifySelectedGameHeading("Jogar Jogo da Velha online (Tic Tac Toe)");
    }
}