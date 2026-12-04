package battleship.suite129846.pages;

import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;
import com.codeborne.selenide.ClickOptions;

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
        sleep(2000);
        return rulesHeading.getText();
    }

    /**
     * Inicia uma partida contra o robô e preenche o nickname caso seja solicitado.
     */
    public void startGameAgainstRobot(String nickname) {
        playAgainstRobotButton.shouldBe(visible).click();
        sleep(1200);
        enterNicknameIfPrompted(nickname);
    }

    /**
     * Obtém o texto do cabeçalho do tabuleiro de posicionamento do jogador.
     */
    public String getPlayerShipsHeaderText() {
        playerShipsHeader.shouldBe(visible).scrollIntoView("{behavior: 'smooth', block: 'center'}");
        sleep(2000);
        return playerShipsHeader.getText();
    }

    /**
     * Obtém o texto da opção de partida online contra jogador aleatório.
     */
    public String getRandomPlayerOptionText() {

        sleep(1200);
        return randomPlayerOption.shouldBe(visible).getText();
    }

    /**
     * Inicia a procura por uma partida online contra adversário aleatório.
     */
    public void startOnlineMatchAgainstRandomPlayer(String nickname) {
        randomPlayerOption.shouldBe(visible)
                .scrollIntoView("{behavior: 'smooth', block: 'center'}");
        sleep(1200);
        try {
            randomPlayerOption.click();
        } catch (AssertionError e) {
            randomPlayerOption.click(ClickOptions.usingJavaScript());
        }
        enterNicknameIfPrompted(nickname);
        sleep(2000);
    }

    /**
     * Regressa ao catálogo da página inicial através da ligação "Início".
     */
    public PapergamesHomePage returnToHomeCatalog() {
        homeLink.shouldBe(visible).click();
        sleep(1500);
        return page(PapergamesHomePage.class);
    }

    /**
     * Preenche e confirma o nickname caso a janela modal de visitante surja.
     */
    private void enterNicknameIfPrompted(String nickname) {
        try {
            nicknameInput.shouldBe(visible, Duration.ofSeconds(3)).setValue(nickname);
            sleep(1000);
            if (confirmNicknameButton.is(visible)) {
                confirmNicknameButton.click();
            } else {
                nicknameInput.pressEnter();

            }
            sleep(1500);
        } catch (AssertionError ignored) {
            // O perfil de visitante já está ativo na sessão
        }
    }
}