package utils.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.uiActions.ElementActions;
import utils.uiActions.ElementWaits;

public class ForgotPasswordPage {

    // Variables
    private WebDriver driver;
    private ElementActions action;
    private ElementWaits wait;

    // Constructor
    public ForgotPasswordPage (WebDriver driver){
        this.driver = driver;
        this.action = new ElementActions();
        this.wait = new ElementWaits();
    }

    // Locators
    private final By ForgotPasswordText = By.cssSelector("header.page-header");

    // Methods
    public String getForgotPasswordText(){
        return action.getText(wait.explicitWaitWithByVisibility(ForgotPasswordText,driver,5));
    }


}
