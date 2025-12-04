package utils.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.uiActions.ElementActions;
import utils.uiActions.ElementWaits;
import utils.uiActions.Scrolling;
import utils.uiActions.SelectElements;

public class CheckoutPage {
    // Variables
    private WebDriver driver;
    private ElementActions action;
    private ElementWaits wait;
    private Scrolling scroll;
    private SelectElements select;

    //Constructor
    public CheckoutPage (WebDriver driver){
        this.driver = driver;
        this.action = new ElementActions();
        this.wait = new ElementWaits();
        this.scroll = new Scrolling();
        this.select = new SelectElements();
    }

    // Locators
    private final By signInButton = By.cssSelector("a[href=\"#checkout-login-form\"]");
    private final By loginEmail = By.cssSelector("input[autocomplete=\"email\"]");
    private final By loginPassword = By.xpath("//input[contains(@autocomplete,\"email\")]//following::input[@type=\"password\"]");
    private final By continueLoginButton = By.cssSelector("button[data-link-action=\"sign-in\"]");
    private final By incorrectLoginMsg = By.cssSelector("li.alert");
    private final By addressMsg = By.xpath("//p[contains(text(),\"The selected address will be used both\")]");
    private final By addressField = By.cssSelector("input[id=\"field-address1\"]");
    private final By deleteExistedAddress = By.cssSelector("a[data-link-action=\"delete-address\"]"); //this
    private final By cityField = By.id("field-city");
    private final By postalField = By.id("field-postcode");
    private final By stateDropDown = By.id("field-id_state");
    private final By countryDropDown = By.id("field-id_country");
    private final By checkboxButton = By.id("use_same_address");
    private final By continueButtonAddress = By.cssSelector("button[name=\"confirm-addresses\"]");
    private final By PickUpInStoreText = By.cssSelector("label[for=\"delivery_option_1\"] span.carrier-delay");
    private final By continueButtonShippingMethod = By.cssSelector("button[name=\"confirmDeliveryOption\"]");
    private final By freeShippingMethod = By.cssSelector("label[for=\"delivery_option_1\"]");
    private final By taxShippingMethod = By.cssSelector("label[for=\"delivery_option_2\"]");
    private final By freeText = By.cssSelector("div#cart-subtotal-shipping span.value");
    private final By _7dollarsText = By.xpath("//span[contains(text(),\" $7.00\")]");
    private final By noPaymentMethodMsg = By.cssSelector("div.payment-options p.alert");
    private final By payByBankRadioButton = By.cssSelector("label[for=\"payment-option-1\"]"); //this
    private final By payByCheckRadioButton = By.cssSelector("label[for=\"payment-option-2\"]");
    private final By termsServiceAgreement = By.cssSelector("label[for=\"conditions_to_approve[terms-and-conditions]\"]");
    private final By placeOrderButton = By.xpath("//button[contains(text(),\"Place order\")]");

    // Methods

    public String getSignInText(){
        return action.getText(wait.explicitWaitWithByVisibility(signInButton,driver,5));
    }

    public CheckoutPage clickSignInButton(){
        action.Click(wait.explicitWaitWithByClickable(signInButton,driver,5));
        return this;
    }

    public CheckoutPage enterLoginEmail(String userName){
        action.SendKeys(wait.explicitWaitWithByVisibility(loginEmail,driver,5),userName);
        return this;
    }

    public CheckoutPage enterLoginPassword(String password){
        action.SendKeys(wait.explicitWaitWithByVisibility(loginPassword,driver,5),password);
        return this;
    }

    public CheckoutPage clickContinueLoginButton(){
        action.Click(wait.explicitWaitWithByClickable(continueLoginButton,driver,5));
        return this;
    }

    public CheckoutPage clickDeleteExistedAddressButton(){
        wait.clickWithFluentWait(driver,deleteExistedAddress,20,250);
        return this;
    }

    public String getAddressMessageText(){
        return action.getText(wait.explicitWaitWithByVisibility(addressMsg,driver,5));
    }

    public String getIncorrectLoginMsg(){
        return action.getText(wait.explicitWaitWithByVisibility(incorrectLoginMsg,driver,5));
    }

    public WebElement AddressField(){
        return wait.explicitWaitWithByClickable(addressField,driver,5);
    }

    public CheckoutPage enterAddressField(String address){
        scroll.ScrollingByElement(driver,AddressField());
        action.SendKeys(AddressField(),address);
        return this;
    }

    public WebElement CityField(){
        return wait.explicitWaitWithByClickable(cityField,driver,5);
    }

    public CheckoutPage enterCityField(String city){
        scroll.ScrollingByElement(driver,CityField());
        action.SendKeys(CityField(),city);
        return this;
    }

    public WebElement postalField(){
        return wait.explicitWaitWithByClickable(postalField,driver,5);
    }

    public CheckoutPage enterPostalField(String postalCode){
        scroll.ScrollingByElement(driver,postalField());
        action.SendKeys(postalField(),postalCode);
        return this;
    }

    public WebElement stateDropDown(){
        return wait.explicitWaitWithByClickable(stateDropDown,driver,5);
    }

    public CheckoutPage selectItemFromStateDropMenu(String value){
        scroll.ScrollingByElement(driver,stateDropDown());
        select.selectByVisibleText(stateDropDown(),value);
        return this;
    }

    public WebElement countryDropDown(){
        return wait.explicitWaitWithByClickable(countryDropDown,driver,5);
    }

    public CheckoutPage selectItemFromCountryDropDownMenu(String value){
        scroll.ScrollingByElement(driver,countryDropDown());
        select.selectByVisibleText(countryDropDown(),value);
        return this;
    }

    public WebElement checkboxButton(){
        return wait.explicitWaitWithByClickable(checkboxButton,driver,5);
    }

    public CheckoutPage clickCheckbox(){
        scroll.ScrollingByElement(driver,checkboxButton());
        action.Click(checkboxButton());
        return this;
    }

    public WebElement continueButtonAddress(){
        return wait.explicitWaitWithByClickable(continueButtonAddress,driver,7);
    }

    public CheckoutPage clickContinueButtonAddress(){
        scroll.ScrollingByElement(driver,continueButtonAddress());
        action.Click(continueButtonAddress());
        return this;
    }

    public String getPickUpInStoreText(){
        return action.getText(wait.explicitWaitWithByVisibility(PickUpInStoreText,driver,5));
    }

    public CheckoutPage clickContinueButtonShippingMethod(){
        action.Click(wait.explicitWaitWithByClickable(continueButtonShippingMethod,driver,5));
        return this;
    }

    public String getFreeText(){
        return action.getText(wait.explicitWaitWithByVisibility(freeText,driver,5));
    }

    public String get7dollarsText(){
        return action.getText(wait.explicitWaitWithByVisibility(_7dollarsText,driver,5));

    }

    public String getNoPaymentMethodMsg(){
       return   action.getText(wait.explicitWaitWithByVisibility(noPaymentMethodMsg,driver,5));
    }

    public CheckoutPage clickFreeShippingMethod(){
        action.Click(wait.explicitWaitWithByClickable(freeShippingMethod,driver,5));
        return this;
    }

    public CheckoutPage clickPayByBankRadioButton(){
        wait.clickWithFluentWait(driver,payByBankRadioButton,20,5);
        return this;
    }

    public CheckoutPage clickTaxShippingMethod(){
        action.Click(wait.explicitWaitWithByClickable(taxShippingMethod,driver,5));
        return this;
    }

    public String getPayByBankText(){
        return action.getText(wait.explicitWaitWithByVisibility(payByBankRadioButton,driver,5));

    }

    public CheckoutPage clickPayByCheckRadioButton(){
        action.Click(wait.explicitWaitWithByClickable(payByCheckRadioButton,driver,5));
        return this;
    }

    public WebElement termsServiceAgreementRadioButton(){
        return wait.explicitWaitWithByClickable(termsServiceAgreement,driver,5);
    }

    public WebElement placeOrderButton(){
       return wait.explicitWaitWithByClickable(placeOrderButton,driver,5);
    }

    public CheckoutPage clickServiceAgreementRadioButton(){
        scroll.ScrollingByElement(driver,termsServiceAgreementRadioButton());
        action.Click(termsServiceAgreementRadioButton());
        return this;
    }

    public OrderConfirmationPage clickPlaceOrderButton(){
        scroll.ScrollingByElement(driver,placeOrderButton());
        action.Click(placeOrderButton());
        return new OrderConfirmationPage(driver);
    }

}
