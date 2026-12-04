package suite131589.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import suite131589.pages.UserStory3Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Classe de testes JUnit + Selenide responsável por validar a User Story 3:
 * Consulta do histórico de partidas de Batalha Naval.
 *
 * @author 131589
 */
public class UserStory3SelenideTest {

    private UserStory3Page userStory3Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1400x838";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory3Page = new UserStory3Page();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Testa a navegação direta para o histórico de partidas de Batalha Naval
     * e verifica a presença do título da página.
     */
    @Test
    public void testConsultarHistoricoPartidas() {
        userStory3Page.abrirPaginaHistorico();
        userStory3Page.verificarElementoHistoricoPresente();
    }
}