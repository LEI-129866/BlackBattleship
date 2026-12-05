package selenide129884.pages;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class (Selenide) para a User Story 7: Gerar convite privado numa sala de Batalha Naval.
 */
public class UserStory7Page {

    private final SelenideElement playWithFriendButton = $x("//button[contains(., 'friend') or contains(., 'Friend') or contains(., 'amigo') or contains(@class, 'friend')]");
    private final SelenideElement gameContainer = $("main");

    /**
     * Navega para a página principal do jogo Battleship.
     *
     * @return a própria instância de UserStory7Page
     */
    public UserStory7Page openBattleshipPage() {
        open("https://papergames.io/en/battleship");
        return this;
    }

    /**
     * Clica na opção de jogar com um amigo para gerar sala/convite privado.
     *
     * @return a própria instância de UserStory7Page
     */
    public UserStory7Page clickPlayWithFriend() {
        playWithFriendButton.shouldBe(visible).click();
        return this;
    }

    /**
     * Valida que a área do jogo/sala carregou e está visível.
     */
    public void verifyGameAreaIsVisible() {
        gameContainer.shouldBe(visible);
    }
}