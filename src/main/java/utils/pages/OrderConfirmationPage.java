package utils.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.uiActions.ElementActions;
import utils.uiActions.ElementWaits;

public class OrderConfirmationPage {
    // Variables
    private WebDriver driver;
    private ElementActions action;
    private ElementWaits wait;
    //Constructor
    public OrderConfirmationPage(WebDriver driver){
        this.driver = driver;
        this.action = new ElementActions();
        this.wait = new ElementWaits();
    }

    // Locators
    private final By successOrderMessage = By.xpath("//h3[contains(.,\"Your order is confirmed\")]");
    private final By signOutButton = By.cssSelector("div.user-info a[href*=\"mylogout=\"]");
    private final By signInText = By.cssSelector("div.user-info span.hidden-sm-down");

    // Methods

    public String getSuccessOrderMessage(){
        return action.getText(wait.explicitWaitWithByVisibility(successOrderMessage,driver,5));
    }

    public OrderConfirmationPage clicksSignOutButton(){
        action.Click(wait.explicitWaitWithByClickable(signOutButton,driver,5));
        return this;
    }

    public String getSignInText(){
        return action.getText(wait.explicitWaitWithByVisibility(signInText,driver,5));
    }
}
