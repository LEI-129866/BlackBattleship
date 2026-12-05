package selenide129884.pages;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class (Selenide) para a User Story 14: Consultar torneios no Papergames.io.
 */
public class UserStory14Page {

    private final SelenideElement tournamentsContainer = $("main");

    /**
     * Abre a página da lista de torneios do utilizador.
     *
     * @return a própria instância de UserStory14Page
     */
    public UserStory14Page openMyTournaments() {
        open("https://papergames.io/en/t/my-tournaments");
        return this;
    }

    /**
     * Abre a página de um campeonato específico.
     *
     * @return a própria instância de UserStory14Page
     */
    public UserStory14Page openSpecificTournament() {
        open("https://papergames.io/en/t/_Tq2lH3X2");
        return this;
    }

    /**
     * Valida que o contentor da página de torneios está visível.
     */
    public void verifyTournamentsDisplayed() {
        tournamentsContainer.shouldBe(visible);
    }
}