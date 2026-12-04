package suite131589.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import suite131589.pages.UserStory12Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Classe de testes JUnit + Selenide responsável por validar a User Story 12:
 * Acesso e visualização da página de gestão de amigos.
 *
 * @author 131589
 */
public class UserStory12SelenideTest {

    private UserStory12Page userStory12Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1295x760";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory12Page = new UserStory12Page();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Testa a navegação para a página de amigos e verifica se a respetiva secção é apresentada.
     */
    @Test
    public void testAcessoGestaoAmigos() {
        userStory12Page.abrirPaginaAmigos();
        userStory12Page.verificarSecaoAmigosPresente();
    }
}