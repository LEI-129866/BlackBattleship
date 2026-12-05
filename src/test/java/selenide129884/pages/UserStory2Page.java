package selenide129884.pages;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class (Selenide) para a User Story 2: Aceder à loja virtual de avatares no Papergames.io.
 */
public class UserStory2Page {

    private final SelenideElement shopLink = $("a[href*='/shop/avatars'], a[href*='/shop']");
    private final SelenideElement pageContent = $("h1, .shop-title, main");

    /**
     * Abre diretamente a página da loja de avatares.
     *
     * @return a própria instância de UserStory2Page para encadeamento fluente
     */
    public UserStory2Page openAvatarsShop() {
        open("https://papergames.io/en/shop/avatars");
        return this;
    }

    /**
     * Valida com espera automática do Selenide que o conteúdo principal da loja está visível.
     */
    public void verifyShopIsDisplayed() {
        pageContent.shouldBe(visible);
    }

    /**
     * Devolve o elemento do link da loja.
     *
     * @return SelenideElement correspondente ao link da loja
     */
    public SelenideElement getShopLink() {
        return shopLink;
    }
}
