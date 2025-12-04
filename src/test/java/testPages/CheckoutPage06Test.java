package testPages;

import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.pages.CheckoutPage;
import utils.pojo.DataHelperMethods;
import utils.uiActions.ElementActions;
import validations.Assertions;

import static utils.driverFactory.DriverManager.*;

public class CheckoutPage06Test {

    @Parameters({"URL","BrowserName"})
    @BeforeMethod(alwaysRun = true)
    public void openBrowser(String Url, String browserName, ITestContext context){

        createDriver(browserName,context);
        new ElementActions()
                .websiteNavigation(getDriver(),
                        Url)
                .enterSearchField(new DataHelperMethods()
                        .getSearchKeysData()
                        .getFirst()
                        .getSearchKey1())
                .clickSearchButton()
                .clickNotebookProduct()
                .clearQuantityField()
                .enterQuantityField(new DataHelperMethods()
                        .getProductPageData()
                        .getFirst()
                        .getQuantity1())
                .clickAddToCartButton()
                .clickProceedToCheckoutButton()
                .clickCheckoutButton();
    }

    @Test
    public void signInSuccessfully(){
       String text = new CheckoutPage(getDriver())
               .clickSignInButton()
               .enterLoginEmail(new DataHelperMethods()
                       .getLoginPageData()
                       .getFirst()
                       .getValidEmail())
               .enterLoginPassword(new DataHelperMethods()
                       .getLoginPageData()
                       .getFirst()
                       .getPassword())
               .clickContinueLoginButton()
               .getAddressMessageText();

        new Assertions().assertTrueString(text,
                new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getAddressSelectedBothText()
                ,"assert 1 error message");
        new Assertions().assertAll();
    }

    @Test
    public void loginWithInvalidEmail(){
        String text = new CheckoutPage(getDriver())
                .clickSignInButton()
                .enterLoginEmail(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getInvalidEmail())
                .enterLoginPassword(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getPassword())
                .clickContinueLoginButton()
                .getIncorrectLoginMsg();

        new Assertions().assertEqualsString(text,
                new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getIncorrectLoginMessage(),
                "assert 2 error message");
        new Assertions().assertAll();
    }

    @Test
    public void enterAddressSuccessfully(){
    String text = new CheckoutPage(getDriver())
         .clickSignInButton()
         .enterLoginEmail(new DataHelperMethods()
                 .getLoginPageData()
                 .getFirst()
                 .getValidEmail())
         .enterLoginPassword(new DataHelperMethods()
                 .getLoginPageData()
                 .getFirst()
                 .getPassword())
         .clickContinueLoginButton()
         .clickDeleteExistedAddressButton()
         .enterAddressField(new DataHelperMethods()
                 .getCheckoutPageData()
                 .getFirst()
                 .getAddress1())
         .enterCityField(new DataHelperMethods()
                 .getCheckoutPageData()
                 .getFirst()
                 .getCity1())
         .selectItemFromStateDropMenu(new DataHelperMethods()
                 .getCheckoutPageData()
                 .getFirst()
                 .getState())
         .enterPostalField(new DataHelperMethods()
                 .getCheckoutPageData()
                 .getFirst()
                 .getPostalCode())
         .selectItemFromCountryDropDownMenu(new DataHelperMethods()
                 .getCheckoutPageData()
                 .getFirst()
                 .getCountry1())
         .clickContinueButtonAddress()
         .getPickUpInStoreText();

        new Assertions().assertEqualsString(text,
                new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getPickupText(),
                "assert 3 error message");
        new Assertions().assertAll();
    }

    @Test
    public void test_ChooseFreeShippingMethod(){
        String text = new CheckoutPage(getDriver())
                .clickSignInButton()
                .enterLoginEmail(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getValidEmail())
                .enterLoginPassword(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getPassword())
                .clickContinueLoginButton()
                .clickDeleteExistedAddressButton()
                .enterAddressField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getAddress1())
                .enterCityField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getCity1())
                .selectItemFromStateDropMenu(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getState())
                .enterPostalField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getPostalCode())
                .selectItemFromCountryDropDownMenu(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getCountry1())
                .clickContinueButtonAddress()
                .clickFreeShippingMethod()
                .getFreeText();

        new Assertions().assertEqualsString(text,
                new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getFreeText(),
                "assert 4 error message");
        new Assertions().assertAll();
    }

    @Test
    public void test_ChooseTaxShippingMethod(){
        String text = new CheckoutPage(getDriver())
                .clickSignInButton()
                .enterLoginEmail(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getValidEmail())
                .enterLoginPassword(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getPassword())
                .clickContinueLoginButton()
                .clickDeleteExistedAddressButton()
                .enterAddressField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getAddress1())
                .enterCityField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getCity1())
                .selectItemFromStateDropMenu(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getState())
                .enterPostalField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getPostalCode())
                .selectItemFromCountryDropDownMenu(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getCountry1())
                .clickContinueButtonAddress()
                .clickTaxShippingMethod().get7dollarsText();

        new Assertions().assertEqualsString(text,
                new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getTaxShippingPrice(),
                "assert 5 error message");
        new Assertions().assertAll();
    }

    @Test
    public void test_NoShippingMethodMsg(){
        String text = new CheckoutPage(getDriver())
                .clickSignInButton()
                .enterLoginEmail(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getValidEmail())
                .enterLoginPassword(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getPassword())
                .clickContinueLoginButton()
                .clickDeleteExistedAddressButton()
                .enterAddressField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getAddress1())
                .enterCityField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getCity1())
                .selectItemFromStateDropMenu(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getState())
                .enterPostalField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getPostalCode())
                .selectItemFromCountryDropDownMenu(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getCountry1())
                .clickContinueButtonAddress()
                .clickTaxShippingMethod()
                .clickContinueButtonShippingMethod()
                .getNoPaymentMethodMsg();

        new Assertions().assertEqualsString(text,
                new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getNoPaymentText(),
                "assert 6 error message");
        new Assertions().assertAll();
    }

    @Test
    public void test_ShippingMethod(){
        String text = new CheckoutPage(getDriver())
                .clickSignInButton()
                .enterLoginEmail(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getValidEmail())
                .enterLoginPassword(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getPassword())
                .clickContinueLoginButton()
                .clickDeleteExistedAddressButton()
                .enterAddressField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getAddress2())
                .enterCityField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getCity2())
                .selectItemFromStateDropMenu(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getState())
                .enterPostalField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getPostalCode())
                .selectItemFromCountryDropDownMenu(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getCountry2())
                .clickContinueButtonAddress()
                .clickTaxShippingMethod()
                .clickContinueButtonShippingMethod()
                .getPayByBankText();

        new Assertions().assertEqualsString(text,
                new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getPayByBankText(),
                "assert 7 error message");
        new Assertions().assertAll();
    }

    @Test(groups = "Smoke Tests")
    public void test_SuccessOrderMsg(){
        String text = new CheckoutPage(getDriver())
                .clickSignInButton()
                .enterLoginEmail(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getValidEmail())
                .enterLoginPassword(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getPassword())
                .clickContinueLoginButton()
                .clickDeleteExistedAddressButton()
                .enterAddressField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getAddress2())
                .enterCityField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getCity2())
                .selectItemFromStateDropMenu(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getState())
                .enterPostalField(new DataHelperMethods()
                        .getCheckoutPageData()
                        .getFirst()
                        .getPostalCode())
                .clickContinueButtonAddress()
                .clickContinueButtonShippingMethod()
                .clickPayByBankRadioButton()
                .clickServiceAgreementRadioButton()
                .clickPlaceOrderButton()
                .getSuccessOrderMessage();

        new Assertions().assertTrueString(text,
                new DataHelperMethods()
                        .getOrderConfirmationData()
                        .getFirst()
                        .getOrderConfirmedText(),
                "assert 8 error message");
        new Assertions().assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(){
        tearDown();
    }
}
