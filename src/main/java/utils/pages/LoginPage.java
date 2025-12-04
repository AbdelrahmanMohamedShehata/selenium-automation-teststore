package utils.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.uiActions.ElementActions;
import utils.uiActions.ElementWaits;
import utils.uiActions.Scrolling;

public class LoginPage {
    // Variables
    private WebDriver driver;
    private ElementActions action;
    private ElementWaits wait;
    //Constructor
    public LoginPage (WebDriver driver){
        this.driver = driver;
        this.action = new ElementActions();
        this.wait = new ElementWaits();
    }

    // Locators
    private final By loginToAccountTxt = By.cssSelector("header.page-header");
    private final By loginEmail = By.id("field-email");
    private final By loginPassword = By.id("field-password");
    private final By forgottenPassword = By.cssSelector("a[href*=\"controller=password\"]");
    private final By loginButton = By.id("submit-login");
    private final By successResetPasswordMessage = By.cssSelector("button[data-dismiss=\"alert\"]");
    private final By incorrectLoginMsg = By.cssSelector("li.alert");
    private final By showPasswordButton = By.cssSelector("button[data-action=\"show-password\"]");
    // Methods

    public String getLoginToAccountTxt(){
        return action.getText(wait.explicitWaitWithByVisibility(loginToAccountTxt,driver,5));

    }

    public LoginPage enterLoginEmail(String userName){
        action.SendKeys(wait.explicitWaitWithByVisibility(loginEmail,driver,5),userName);
        return this;
    }

    public LoginPage enterLoginPassword(String password){
        action.SendKeys(wait.explicitWaitWithByVisibility(loginPassword,driver,5),password);
        return this;
    }

    public LoginPage clickShowPasswordButton(String password){
        action.SendKeys(wait.explicitWaitWithByVisibility(showPasswordButton,driver,5),password);
        return this;
    }

    public String getSuccessResetPasswordMessage(){
        return action.getText(wait.explicitWaitWithByVisibility(successResetPasswordMessage,driver,5));
    }

    public WebElement loginButton(){
        return wait.explicitWaitWithByClickable(loginButton,driver,5);
    }

    public HomePage clickLoginButtonWithoutErrorMsg(){
        action.Click(wait.explicitWaitWithByClickable(loginButton,driver,5));
        return new HomePage(driver);
    }

    public LoginPage clickLoginButtonWithErrorMsg(){
        action.Click(wait.explicitWaitWithByClickable(loginButton,driver,5));
        return this;
    }

    public ForgotPasswordPage clickForgottenPasswordButton(){
        action.Click(wait.explicitWaitWithByClickable(forgottenPassword,driver,5));
        return new ForgotPasswordPage(driver);
    }

    public String getIncorrectLoginMsg(){
        return action.getText(wait.explicitWaitWithByVisibility(incorrectLoginMsg,driver,5));
    }
}
