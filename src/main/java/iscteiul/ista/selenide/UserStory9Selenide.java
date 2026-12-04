package iscteiul.ista.selenide;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class (versão Selenide) correspondente à User Story 9:
 * Permite iniciar uma partida de Batalha Naval contra o robot na plataforma PaperGames
 * e efetuar disparos sobre coordenadas do tabuleiro adversário.
 */
public class UserStory9Selenide {

    private final SelenideElement cookieConsentButton = $(".fc-cta-consent, .fc-data-preferences-accept-all");
    private final SelenideElement battleshipGameCard = $(".game-item:nth-child(1) .img-fluid");
    private final SelenideElement playVsRobotButton = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement nicknameInput = $("input.input-xl");
    private final SelenideElement confirmNicknameButton = $(".p-3 > .btn");
    private final ElementsCollection opponentBoardCells = $$("app-battleship-board:last-of-type td, .hover");

    public void openHomePage() {
        Configuration.browserSize = "1800x1130";
        Configuration.timeout = 15000;
        open("https://papergames.io/en/");
        acceptCookiesIfPresent();
    }

    public void acceptCookiesIfPresent() {
        try {
            cookieConsentButton.shouldBe(Condition.visible, Duration.ofSeconds(4)).click();
        } catch (Throwable ignored) {
            // A janela de cookies não apareceu nesta sessão
        }
    }

    public void selectBattleshipGame() {
        battleshipGameCard.shouldBe(Condition.visible).click();
    }

    public void clickPlayAgainstRobot() {
        playVsRobotButton.shouldBe(Condition.visible).click();
    }

    public void confirmNicknameAndStart(String nickname) {
        acceptCookiesIfPresent(); // Garante que o popup de cookies não bloqueia o formulário
        try {
            nicknameInput.shouldBe(Condition.visible, Duration.ofSeconds(4));
            String currentValue = nicknameInput.getValue();
            if (currentValue == null || currentValue.isEmpty()) {
                nicknameInput.setValue(nickname);
            }
        } catch (Throwable ignored) {
            // O campo de nickname já se encontra preenchido
        }
        confirmNicknameButton.shouldBe(Condition.enabled).click();
        sleep(2500);
    }

    public void fireAtCoordinate(int cellIndex) {
        opponentBoardCells.shouldBe(CollectionCondition.sizeGreaterThan(0));
        if (opponentBoardCells.size() > cellIndex) {
            opponentBoardCells.get(cellIndex).shouldBe(Condition.visible).click();
        } else {
            opponentBoardCells.first().shouldBe(Condition.visible).click();
        }
        sleep(1500);
    }

    public boolean isBoardVisible() {
        return !opponentBoardCells.isEmpty();
    }
}