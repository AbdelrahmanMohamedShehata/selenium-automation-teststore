package utils.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.uiActions.ElementActions;
import utils.uiActions.ElementWaits;
import utils.uiActions.Scrolling;

public class CartPage {
    // Variables
    private WebDriver driver;
    private ElementActions action;
    private ElementWaits wait;
    private Scrolling scroll;
    //Constructor
    public CartPage (WebDriver driver){
        this.driver = driver;
        this.action = new ElementActions();
        this.wait = new ElementWaits();
        this.scroll = new Scrolling();
    }

    // Locators
    private final By shoppingCartText = By.cssSelector("h1.h1");
    private final By quantityMugFieldInCart = By.cssSelector("input[data-product-id=\"6\"]");
    private final By quantityNoteBookFieldInCart = By.cssSelector("input[data-product-id=\"18\"]");
    private final By removeMugFromCart = By.cssSelector("a[data-id-product=\"6\"]");
    private final By removeNoteBookFromCart = By.cssSelector("a[href*=\"delete=1&id_product=18&id_product_attribute=36\"]");
    private final By ProceedToCheckoutButton = By.cssSelector("a[href*=\"controller=order\"]");
    private final By continueShoppingButton = By.xpath("(//a[contains(@href,\"teststore.automation\")])[2]");
    private final By emptyCartMessage =By.cssSelector("span.no-items"); // this
    private final By decreaseArrowQuantityButton = By.cssSelector("button.js-decrease-product-quantity");

    // Methods
    public String getShoppingCartText(){
        return action.getText(wait.explicitWaitWithByVisibility(shoppingCartText,driver,5));
    }

    public CartPage enterQuantityMugFieldInCart(String quantityNumber){
        action.SendKeys(quantityMugField(),quantityNumber);
        return this;
    }

    public CartPage enterQuantityNoteBookFieldInCart(String quantityNumber){
        action.SendKeys(quantityNotebookField(),quantityNumber);
        return this;
    }

    public WebElement quantityMugField(){
        return wait.explicitWaitWithByVisibility(quantityMugFieldInCart,driver,5);
    }

    public WebElement quantityNotebookField(){
        return wait.explicitWaitWithByVisibility(quantityNoteBookFieldInCart,driver,5);
    }

    public CartPage clearQuantityMugFieldInCart(){
        action.selectAllByKeys(quantityMugField());
        action.deleteByKeys(quantityMugField());
       return this;
    }

    public CartPage clearQuantityNoteBookFieldInCart(){
        action.selectAllByKeys(quantityNotebookField());
        action.deleteByKeys(quantityNotebookField());
        return this;
    }

    public CartPage clickRemoveMugFromCart(){
        action.Click(wait.explicitWaitWithByClickable(removeMugFromCart,driver,5));
        return this;
    }

    public CartPage clickDecreaseQuantityButton(){
        action.Click(wait.explicitWaitWithByClickable(
                decreaseArrowQuantityButton,driver,7));
        return this;
    }

    public CartPage clickRemoveNoteBookFromCart(){
        action.Click(wait.explicitWaitWithByClickable(removeNoteBookFromCart,driver,5));
        return this;
    }

    public String getEmptyCartMessage(){
        return action.getText(wait.explicitWaitWithByVisibility(emptyCartMessage,driver,5));
    }

    public WebElement checkoutButton(){
        return wait.explicitWaitWithByClickable(ProceedToCheckoutButton,driver,5);
    }

    public CheckoutPage clickCheckoutButton(){
        scroll.ScrollingByElement(driver,checkoutButton());
        action.Click(checkoutButton());
        return new CheckoutPage(driver);
    }


    public HomePage clickContinueShoppingButton(){
        scroll.ScrollingByElement(driver,checkoutButton());
        action.Click(wait.explicitWaitWithByClickable(continueShoppingButton,driver,5));
        return new HomePage(driver);
    }

}
