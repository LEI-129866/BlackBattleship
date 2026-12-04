package battleship.suite129846.tests;

import battleship.suite129846.pages.BattleshipPage;
import battleship.suite129846.pages.PapergamesHomePage;
import battleship.suite129846.pages.TicTacToePage;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test Suite em Selenide (Page Object Model + Page Factory)
 * para as User Stories 4, 5, 6 e 17 (LEI-129846).
 */
public class BattleshipSuiteTest_129846 {

    private PapergamesHomePage homePage;

    @BeforeAll
    public static void configureSelenide() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "1470x923";
        Configuration.timeout = 10000;
    }

    @BeforeEach
    public void setUp() {
        homePage = open(PapergamesHomePage.URL, PapergamesHomePage.class)
                .acceptCookiesIfPresent();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    @DisplayName("US 4: Consultar as regras da Batalha Naval")
    public void testUserStory4_ConsultarRegrasBatalhaNaval() {
        BattleshipPage battleshipPage = homePage.selectBattleshipGame();

        assertEquals("Regras da Batalha Naval", battleshipPage.getBattleshipRulesTitle());
    }

    @Test
    @DisplayName("US 5: Iniciar partida de Batalha Naval contra o robô")
    public void testUserStory5_IniciarPartidaContraRobo() {
        BattleshipPage battleshipPage = homePage.selectBattleshipGame();
        battleshipPage.startGameAgainstRobot("lei-129846");

        assertEquals("Seus navios", battleshipPage.getPlayerShipsHeaderText());
    }

    @Test
    @DisplayName("US 6: Validar e iniciar partida online contra jogador aleatório")
    public void testUserStory6_PartidaOnlineJogadorAleatorio() {
        BattleshipPage battleshipPage = homePage.selectBattleshipGame();

        assertEquals("com jogador aleatório", battleshipPage.getRandomPlayerOptionText());
        battleshipPage.startOnlineMatchAgainstRandomPlayer("lei-129846");
    }

    @Test
    @DisplayName("US 17: Navegar entre jogos no catálogo (Batalha Naval -> Início -> Jogo da Velha)")
    public void testUserStory17_NavegarEntreJogosNoCatalogo() {
        BattleshipPage battleshipPage = homePage.selectBattleshipGame();
        PapergamesHomePage catalogPage = battleshipPage.returnToHomeCatalog();
        TicTacToePage ticTacToePage = catalogPage.selectTicTacToeGame();

        assertEquals("Jogar Jogo da Velha online (Tic Tac Toe)", ticTacToePage.getSelectedGameHeading());
    }
}