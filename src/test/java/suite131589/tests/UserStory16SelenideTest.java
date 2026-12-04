package suite131589.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import suite131589.pages.UserStory16Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Classe de testes JUnit + Selenide responsável por validar a User Story 16:
 * Consulta dos planos de subscrição Plus e Gruppo.
 *
 * @author 131589
 */
public class UserStory16SelenideTest {

    private UserStory16Page userStory16Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1295x760";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory16Page = new UserStory16Page();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Testa a navegação para as páginas dos planos Plus e Gruppo,
     * validando a presença dos respetivos títulos e benefícios.
     */
    @Test
    public void testConsultarPlanosSubscricaoPlusEGruppo() {
        userStory16Page.abrirPaginaPlanoPlus();
        userStory16Page.verificarPlanoPlusVisivel();

        userStory16Page.abrirPaginaPlanoGruppo();
        userStory16Page.verificarPlanoGruppoVisivel();
    }
}