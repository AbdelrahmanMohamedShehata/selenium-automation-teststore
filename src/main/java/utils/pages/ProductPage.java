package utils.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.uiActions.ElementActions;
import utils.uiActions.ElementWaits;
import utils.uiActions.Scrolling;
import utils.uiActions.SelectElements;

public class ProductPage {
    // Variables
    private final WebDriver driver;
    private final ElementActions action;
    private final ElementWaits wait;

    //Constructor
    public ProductPage (WebDriver driver){
        this.driver = driver;
        this.action = new ElementActions();
        this.wait = new ElementWaits();
    }

    // Locators
    private final By productName = By.cssSelector("h1.h1");
    private final By quantityField = By.id("quantity_wanted");
    private final By addToCartButton = By.cssSelector("button[data-button-action=\"add-to-cart\"]"); // this
    private final By continueShoppingButton = By.cssSelector("//button[text()=\"Continue shopping\"]");
    private final By proceedToCheckoutButton= By.xpath("//a[contains(.,\"Proceed to checkout\")]"); // this
    private final By quantityNumberText = By.xpath("(//span[contains(text(),\"Quantity\")])[2]");
    // Methods

    public String getProductName(){
        return action.getText(wait.explicitWaitWithByVisibility(productName,driver,5));
    }

    public String getQuantityNumberText(){
        return action.getText(wait.explicitWaitWithByVisibility(quantityNumberText,driver,5));
    }

    public ProductPage clickAddToCartButton(){
        wait.clickWithFluentWait(driver,addToCartButton,20,250);
        return this;
    }

    public WebElement quantityField(){
        return wait.explicitWaitWithByVisibility(quantityField,driver,5);

    }

    public ProductPage clearQuantityField(){
        action.selectAllByKeys(quantityField());
        action.deleteByKeys(quantityField());
        return this;
    }

    public ProductPage enterQuantityField(String quantityNumber){
        action.SendKeys(quantityField(),quantityNumber);
        return this;
    }

    public HomePage clickContinueShoppingButton(){
        action.Click(wait.explicitWaitWithByClickable(continueShoppingButton,driver,5));
        return new HomePage(driver);
    }

    public CartPage clickProceedToCheckoutButton(){
        wait.clickWithFluentWait(driver,proceedToCheckoutButton,20,5);
        return new CartPage(driver);
    }

}
// https://github.com/AbdelrahmanMohamedShehata/selenium-automation-teststore.git
// Web automation testing project for the Test Store Website using Selenium WebDriver and Java.