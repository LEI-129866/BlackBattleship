package selenide129866.tests;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import selenide129866.pages.UserStory11Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@Feature("Loja Virtual PaperGames")
@Story("User Story 11 - Seleção de Emojis")
public class UserStory11SelenideTest {

    private UserStory11Selenide userStory11Page;

    @BeforeAll
    public static void setupAllure() {
        SelenideLogger.addListener("allure", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    public void setUp() {
        userStory11Page = new UserStory11Selenide();
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    @Description("Valida o acesso à loja virtual de emojis e a interação com a pré-visualização de um produto.")
    public void testBrowseAndSelectEmojiInShop() {
        userStory11Page.openEmojisShopPage();
        Assertions.assertTrue(userStory11Page.getCurrentUrl().contains("/shop/emojis"),
                "O navegador deve estar na página da loja de emojis.");

        userStory11Page.selectEmojiProduct();
        Assertions.assertTrue(userStory11Page.isConfirmationDialogDisplayed(),
                "A janela de pré-visualização/confirmação do emoji deve ser apresentada.");

        userStory11Page.clickConfirmSecondaryOption();
    }
}