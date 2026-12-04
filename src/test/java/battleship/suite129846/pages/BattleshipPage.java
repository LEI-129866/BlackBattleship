package battleship.suite129846.pages;

import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object Class para a página do jogo Batalha Naval no Papergames.
 */
public class BattleshipPage {

    @FindBy(xpath = "//h2[contains(., 'Regras da Batalha Naval')]")
    public SelenideElement rulesHeading;

    @FindBy(xpath = "//button[contains(., 'robô') or contains(., 'computador')]")
    public SelenideElement playAgainstRobotButton;

    @FindBy(xpath = "//*[contains(normalize-space(text()), 'com jogador aleatório')]")
    public SelenideElement randomPlayerOption;

    @FindBy(css = ".input-xl")
    public SelenideElement nicknameInput;

    @FindBy(css = ".p-3 > .btn")
    public SelenideElement confirmNicknameButton;

    @FindBy(xpath = "//*[normalize-space(text())='Seus navios']")
    public SelenideElement playerShipsHeader;

    @FindBy(linkText = "Início")
    public SelenideElement homeLink;

    /**
     * Desloca até à secção de regras da Batalha Naval e devolve o respetivo título.
     */
    public String getBattleshipRulesTitle() {
        rulesHeading.shouldBe(visible).scrollIntoView("{behavior: 'smooth', block: 'center'}");
        return rulesHeading.getText();
    }

    /**
     * Inicia uma partida contra o robô e preenche o nickname caso seja solicitado.
     */
    public void startGameAgainstRobot(String nickname) {
        playAgainstRobotButton.shouldBe(visible).click();
        enterNicknameIfPrompted(nickname);
    }

    /**
     * Obtém o texto do cabeçalho do tabuleiro de posicionamento do jogador.
     */
    public String getPlayerShipsHeaderText() {
        playerShipsHeader.shouldBe(visible).scrollIntoView("{behavior: 'smooth', block: 'center'}");
        return playerShipsHeader.getText();
    }

    /**
     * Obtém o texto da opção de partida online contra jogador aleatório.
     */
    public String getRandomPlayerOptionText() {
        return randomPlayerOption.shouldBe(visible).getText();
    }

    /**
     * Inicia a procura por uma partida online contra adversário aleatório.
     */
    public void startOnlineMatchAgainstRandomPlayer(String nickname) {
        randomPlayerOption.shouldBe(visible).click();
        enterNicknameIfPrompted(nickname);
    }

    /**
     * Regressa ao catálogo da página inicial através da ligação "Início".
     */
    public PapergamesHomePage returnToHomeCatalog() {
        homeLink.shouldBe(visible).click();
        return page(PapergamesHomePage.class);
    }

    /**
     * Preenche e confirma o nickname caso a janela modal de visitante surja.
     */
    private void enterNicknameIfPrompted(String nickname) {
        try {
            nicknameInput.shouldBe(visible, Duration.ofSeconds(3)).setValue(nickname);
            if (confirmNicknameButton.is(visible)) {
                confirmNicknameButton.click();
            } else {
                nicknameInput.pressEnter();
            }
        } catch (AssertionError ignored) {
            // O perfil de visitante já está ativo na sessão
        }
    }
}