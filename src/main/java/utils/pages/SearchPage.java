package utils.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.uiActions.ElementActions;
import utils.uiActions.ElementWaits;

public class SearchPage {
    // Variables
    private WebDriver driver;
    private ElementActions action;
    private ElementWaits wait;

    //Constructor
    public SearchPage (WebDriver driver){
        this.driver = driver;
        this.action = new ElementActions();
        this.wait = new ElementWaits();

    }

    // Locators
    private final By mugProduct = By.cssSelector("a[content*=\"rewrite=mug-the-best-is-yet-to-come\"]");
    private final By notebookProduct = By.xpath("//a[text()=\"Hummingbird notebook\"]"); // this
    private final By searchedProductsFoundMessage = By.cssSelector("#products p");
    private final By searchNoResults = By.id("product-search-no-matches");
    private final By searchResultsTxt = By.id("product-search-no-matches");
    // Methods
    public String getSearchProductsFoundMessage(){
        return action.getText(wait.explicitWaitWithByVisibility(searchedProductsFoundMessage,driver,5));
    }

    public WebElement searchResultsTxt(){
        return wait.explicitWaitWithByPresenceForElement(searchResultsTxt,driver,5);

    }


    public String getSearchNoResults(){
        return action.getText(wait.explicitWaitWithByVisibility(searchNoResults,driver,5));
    }

    public WebElement mugProduct(){
        return wait.explicitWaitWithByClickable(mugProduct,driver,5);
    }

    public WebElement notebookProduct(){
        return wait.explicitWaitWithByClickable(notebookProduct,driver,5);
    }

    public ProductPage clickMugProduct(){
        action.Click(wait.explicitWaitWithByClickable(mugProduct,driver,5));
        return new ProductPage(driver);
    }

    public ProductPage clickNotebookProduct(){
        action.Click(wait.explicitWaitWithByClickable(notebookProduct,driver,5));
        return new ProductPage(driver);
    }

}