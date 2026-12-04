package selenide;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Page Test Class em JUnit Jupiter + Selenide para o cenário {@code UserStoryTest5}.
 */
public class UserStory5SelenideTest {

    private final UserStory5Selenide userStory5Page = new UserStory5Selenide();

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "firefox";
        Configuration.baseUrl = "https://papergames.io";
        Configuration.browserSize = "1470x923";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true));
    }

    @Test
    public void testUserStory5() {
        userStory5Page.openHomePage();
        userStory5Page.selectBattleshipGame();
        userStory5Page.startGameAgainstRobot("lei-129846");
        userStory5Page.verifyPlayerShipsHeader("Seus navios");
    }
}