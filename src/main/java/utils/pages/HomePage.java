package utils.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.uiActions.ElementActions;
import utils.uiActions.ElementWaits;
import utils.uiActions.Scrolling;

public class HomePage {

    // Variables
    private WebDriver driver;
    private ElementActions action;
    private ElementWaits wait;

    // Constructor
    public HomePage(WebDriver driver){
        this.driver = driver;
        this.action = new ElementActions();
        this.wait = new ElementWaits();
    }

    // Locators
    private final By websiteTitle = By.cssSelector("img[alt=\"Test Store\"]");
    private final By signInButton = By.cssSelector("a[href*=\"controller=authentication?\"]");
    private final By cartButton = By.cssSelector("a[href*=\"controller=cart&action=show\"]");
    private final By searchField = By.cssSelector("input[aria-label=\"Search\"]");
    private final By LogoutButton = By.cssSelector("div.user-info a[href*=\"mylogout=\"]");
    private final By usernameText =By.cssSelector("a span.hidden-sm-down");
    private final By signInText = By.cssSelector("div.user-info span.hidden-sm-down");

    // Methods
    public String getWebsiteTitleText(){
        return action.getAttribute(wait.explicitWaitWithByVisibility
                (websiteTitle,driver,5),"alt");
    }

    public LoginPage clicksignInButton(){
        action.Click(wait.explicitWaitWithByClickable(signInButton,driver,5));
        return new LoginPage(driver);
    }

    public SearchPage clickSearchButton(){
        action.clickEnterBySendKeys(wait.explicitWaitWithByClickable
                (searchField,driver,5));
        return new SearchPage(driver);
    }

    public CartPage clickCartButton(){
        action.Click(wait.explicitWaitWithByClickable(cartButton,driver,5));
        return new CartPage(driver);
    }

    public HomePage enterSearchField(String searchKey){
        action.SendKeys(wait.explicitWaitWithByVisibility
                (searchField,driver,5),searchKey);
        return this;
    }

    public HomePage clickLogoutButton(){
        action.Click(wait.explicitWaitWithByClickable(LogoutButton,driver,5));
        return this;
    }

    public String getUsernameText(){
        return action.getText(wait.explicitWaitWithByVisibility(usernameText,driver,5));
    }

    public String getSignInText(){
        return action.getText(wait.explicitWaitWithByVisibility(signInText,driver,5));
    }
}
