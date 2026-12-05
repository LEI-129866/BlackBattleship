package selenide129884.pages;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class (Selenide) para a User Story 18: Consultar o registo de atualizações (Changelog).
 */
public class UserStory18Page {

    private final SelenideElement changelogHeader = $("main, h1");

    /**
     * Abre a página de registo de atualizações (Changelog).
     *
     * @return a própria instância de UserStory18Page
     */
    public UserStory18Page openChangelog() {
        open("https://papergames.io/en/changelog");
        return this;
    }

    /**
     * Valida que o cabeçalho e conteúdo do changelog estão visíveis.
     */
    public void verifyChangelogDisplayed() {
        changelogHeader.shouldBe(visible);
    }
}