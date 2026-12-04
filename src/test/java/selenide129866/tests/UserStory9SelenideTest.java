package selenide129866.tests;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import selenide129866.pages.UserStory9Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@Feature("Batalha Naval - Jogabilidade")
@Story("User Story 9 - Disparos contra o robot")
public class UserStory9SelenideTest {

    private UserStory9Selenide userStory9Page;

    @BeforeAll
    public static void setupAllure() {
        SelenideLogger.addListener("allure", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    public void setUp() {
        userStory9Page = new UserStory9Selenide();
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    @Description("Valida o início de partida contra o robot e o disparo em três coordenadas do tabuleiro adversário.")
    public void testFireAtOpponentBoardCoordinates() {
        userStory9Page.openHomePage();
        userStory9Page.selectBattleshipGame();
        userStory9Page.clickPlayAgainstRobot();
        userStory9Page.confirmNicknameAndStart("ines");

        userStory9Page.fireAtCoordinate(12);
        userStory9Page.fireAtCoordinate(24);
        userStory9Page.fireAtCoordinate(36);

        Assertions.assertTrue(userStory9Page.isBoardVisible(),
                "O tabuleiro de Batalha Naval deve permanecer ativo após os disparos.");
    }
}