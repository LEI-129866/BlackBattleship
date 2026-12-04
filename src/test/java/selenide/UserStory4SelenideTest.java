package selenide;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Page Test Class em JUnit Jupiter + Selenide para o cenário {@code UserStoryTest4}.
 */
public class UserStory4SelenideTest {

    private final UserStory4Selenide userStory4Page = new UserStory4Selenide();

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "firefox";
        Configuration.baseUrl = "https://papergames.io";
        Configuration.browserSize = "1470x923";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true));
    }

    @Test
    public void testUserStory4() {
        userStory4Page.openHomePage();
        userStory4Page.selectBattleshipGame();
        userStory4Page.verifyBattleshipRulesTitle("Regras da Batalha Naval");
    }
}