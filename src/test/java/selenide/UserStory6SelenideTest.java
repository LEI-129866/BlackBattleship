package selenide;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Page Test Class em JUnit Jupiter + Selenide para o cenário {@code UserStoryTest6}.
 */
public class UserStory6SelenideTest {

    private final UserStory6Selenide userStory6Page = new UserStory6Selenide();

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "firefox";
        Configuration.baseUrl = "https://papergames.io";
        Configuration.browserSize = "1470x923";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true));
    }

    @Test
    public void testUserStory6() {
        userStory6Page.openHomePage();
        userStory6Page.selectBattleshipGame();
        userStory6Page.verifyRandomPlayerOption("com jogador aleatório");
        userStory6Page.startOnlineMatchAgainstRandomPlayer("lei-129846");
    }
}