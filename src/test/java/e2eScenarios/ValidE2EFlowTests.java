package e2eScenarios;

import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.pages.*;
import utils.pojo.DataHelperMethods;
import utils.uiActions.ElementActions;
import validations.Assertions;

import static utils.driverFactory.DriverManager.*;

public class ValidE2EFlowTests {

    @Parameters({"URL", "BrowserName"})
    @BeforeMethod(alwaysRun = true)
   public void openBrowser(String Url, String browserName,ITestContext context) {
        createDriver(browserName,context);
        new ElementActions()
                .websiteNavigation(getDriver(), Url);
    }

    @Test
    public void loginSuccessfullyAndReturnBack() {
        new HomePage(getDriver()).clicksignInButton()
                .enterLoginEmail(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getValidEmail())
                .enterLoginPassword(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getPassword())
                .clickLoginButtonWithoutErrorMsg();

        new ElementActions()
                .returnBack(getDriver());
        String url = new ElementActions()
                .getCurrentUrl(getDriver());
        new Assertions().assertFalse(url,
                new DataHelperMethods()
                        .getURLsData()
                        .getFirst()
                        .getLoginUrl(),
                "asser 1 error message");
    }

    @Test
    public void logoutAndReturnBack() {
        new HomePage(getDriver())
                .clicksignInButton()
                .enterLoginEmail(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getValidEmail())
                .enterLoginPassword(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getPassword())
                .clickLoginButtonWithoutErrorMsg()
                .clickLogoutButton();
        new ElementActions()
                .returnBack(getDriver());
         String url = new ElementActions()
                 .getCurrentUrl(getDriver());
        new Assertions().assertFalse(url,
                new DataHelperMethods()
                        .getURLsData()
                        .getFirst()
                        .getSignOutUrl(),
                "assert 2 error message");
    }

    @Test
    public void SearchWithValidKey(){
        String message = new HomePage(getDriver())
                .enterSearchField(new DataHelperMethods()
                        .getSearchKeysData()
                        .getFirst()
                        .getSearchKey1())
                .clickSearchButton()
                .getSearchProductsFoundMessage();
        new Assertions().assertTrueString(message,
                new DataHelperMethods()
                        .getSearchResultsMessages()
                        .getFirst()
                        .getProductSearchResultMessage(),
                "assert 3 error Message");
        new Assertions().assertAll();
    }

    @Test
    public void goToCheckoutAndReturnBackToHome() {
        String text = new HomePage(getDriver())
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
                        .getQuantity4())
                .clickAddToCartButton()
                .clickProceedToCheckoutButton()
                .clickCheckoutButton()
                .getSignInText();
        new Assertions().assertEqualsString(text,
                new DataHelperMethods()
                        .getCartPageData()
                        .getFirst()
                        .getSignInText(),
                "assert 4 error message ");

        new ElementActions()
                .returnBack(getDriver());
        String shoppingCartText = new CartPage(getDriver())
                .getShoppingCartText();
        new Assertions()
                .assertEqualsString(shoppingCartText,
                new DataHelperMethods()
                        .getCartPageData()
                        .getFirst()
                        .getShoppingCartText(),
                "assert 5 error message");

        new ElementActions().returnBack(getDriver());
        String url = new ElementActions()
                .getCurrentUrl(getDriver());
        new Assertions().assertTrueString(url,
                new DataHelperMethods()
                        .getURLsData()
                        .getFirst()
                        .getProductUrl(),
                "error message");

        new ElementActions()
                .returnBack(getDriver()); // here removes this #/22-paper_type-ruled from the url
        new ElementActions()
                .returnBack(getDriver()); // here return back to the previous page
        String Url = new ElementActions()
                .getCurrentUrl(getDriver());
        new Assertions().assertTrueString(Url,
                new DataHelperMethods()
                        .getURLsData()
                        .getFirst()
                        .getSearchUrl(),
                "assert 6 error message");

        new ElementActions()
                .returnBack(getDriver());
        String title = new ElementActions()
                .getTitle(getDriver());
        new Assertions()
                .assertEqualsString(title,
                new DataHelperMethods()
                        .getHomePageData()
                        .getFirst()
                        .getWebsiteTitle(),
                "assert 7 error message");
        new Assertions().assertAll();
    }

    @Test
    public void removeTheCart(){
        String Text = new HomePage(getDriver())
                .enterSearchField(new DataHelperMethods()
                        .getSearchKeysData()
                        .getFirst()
                        .getSearchKey2())
                .clickSearchButton()
                .clickMugProduct()
                .enterQuantityField(new DataHelperMethods()
                        .getProductPageData()
                        .getFirst()
                        .getQuantity1())
                .clickAddToCartButton()
                .clickProceedToCheckoutButton()
                .clickRemoveMugFromCart()
                .getEmptyCartMessage();
        new Assertions().assertEqualsString(Text,
                new DataHelperMethods()
                        .getCartPageData()
                        .getFirst()
                        .getEmptyCartMessage(),
                "assert 8 error message");
        new Assertions().assertAll();
    }

    @Test
    public void createOrderSuccessfullyAndReturnBck() {
        new HomePage(getDriver())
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
                        .getQuantity4())
                .clickAddToCartButton()
                .clickProceedToCheckoutButton()
                .clickCheckoutButton()
                .clickSignInButton()
                .enterLoginEmail(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst().getValidEmail())
                .enterLoginPassword(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getPassword())
                .clickContinueLoginButton()
                .clickContinueButtonAddress()
                .clickContinueButtonShippingMethod()
                .clickPayByCheckRadioButton()
                .clickServiceAgreementRadioButton()
                .clickPlaceOrderButton();
        new ElementActions()
                .returnBack(getDriver());
        new ElementActions()
                .returnBack(getDriver());
        String cartEmptyMessage = new CartPage(getDriver())
                .getEmptyCartMessage();
        new Assertions().assertEqualsString(cartEmptyMessage,
                new DataHelperMethods()
                        .getCartPageData()
                        .getFirst()
                        .getEmptyCartMessage(),
                "assert 9 error message");
        new Assertions().assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(){
        tearDown();
    }
}