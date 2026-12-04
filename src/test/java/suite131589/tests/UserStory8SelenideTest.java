package suite131589.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import suite131589.pages.UserStory8Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Classe de testes JUnit + Selenide responsável por validar a User Story 8:
 * Posicionamento dos navios no tabuleiro ao iniciar partida contra o robot.
 *
 * @author 131589
 */
public class UserStory8SelenideTest {

    private UserStory8Page userStory8Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1400x838";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory8Page = new UserStory8Page();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Testa a abertura do jogo Battleship, o início de uma partida contra o robot
     * e a presença do tabuleiro com os navios posicionados.
     */
    @Test
    public void testPosicionamentoNaviosNoTabuleiro() {
        userStory8Page.abrirPaginaBattleship();
        userStory8Page.iniciarPartidaContraRobot();
        userStory8Page.verificarTabuleiroNaviosPresente();
    }
}