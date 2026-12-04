package battleship.suite129846.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object Class para a página do Jogo da Velha (Tic Tac Toe).
 */
public class TicTacToePage {

    @FindBy(css = "h1.h3, h1")
    public SelenideElement gameHeading;

    /**
     * Desloca até ao título principal do jogo e devolve o respetivo texto.
     */
    public String getSelectedGameHeading() {
        gameHeading.shouldBe(visible).scrollIntoView("{behavior: 'smooth', block: 'center'}");
        sleep(2000);
        return gameHeading.getText();
    }
}