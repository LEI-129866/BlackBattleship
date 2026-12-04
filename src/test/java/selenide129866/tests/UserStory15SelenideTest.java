package selenide129866.tests;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import selenide129866.pages.UserStory15Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@Feature("Loja Virtual PaperGames")
@Story("User Story 15 - Moedas Virtuais")
public class UserStory15SelenideTest {

    private UserStory15Selenide userStory15Page;

    @BeforeAll
    public static void setupAllure() {
        SelenideLogger.addListener("allure", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    public void setUp() {
        userStory15Page = new UserStory15Selenide();
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    @Description("Valida a navegação até à secção de moedas virtuais da loja PaperGames.")
    public void testNavigateToVirtualCoinsShop() {
        userStory15Page.openHomePage();
        userStory15Page.navigateToShop();
        userStory15Page.selectVirtualCoinsSection();

        Assertions.assertTrue(userStory15Page.getCurrentUrl().contains("/shop/virtual-coins"),
                "O navegador deve redirecionar para a página de moedas virtuais (/shop/virtual-coins).");
    }
}