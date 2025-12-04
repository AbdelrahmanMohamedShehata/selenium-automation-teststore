package testPages;

import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.pages.OrderConfirmationPage;
import utils.pojo.DataHelperMethods;
import utils.uiActions.ElementActions;
import validations.Assertions;

import static utils.driverFactory.DriverManager.*;

public class OrderConfirmationPage07Test {

    @Parameters({"URL","BrowserName"})
    @BeforeMethod(alwaysRun = true)
    public void openBrowser(String Url, String browserName, ITestContext context){
        createDriver(browserName,context);
        new ElementActions()
                .websiteNavigation(getDriver(), Url)
                .enterSearchField(new DataHelperMethods()
                        .getSearchKeysData()
                        .getFirst()
                        .getSearchKey2())
                .clickSearchButton()
                .clickMugProduct()
                .clearQuantityField()
                .enterQuantityField(new DataHelperMethods()
                        .getProductPageData()
                        .getFirst()
                        .getQuantity1())
                .clickAddToCartButton()
                .clickProceedToCheckoutButton()
                .clickCheckoutButton()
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
                .clickContinueButtonAddress()
                .clickContinueButtonShippingMethod()
                .clickPayByBankRadioButton()
                .clickServiceAgreementRadioButton()
                .clickPlaceOrderButton();
    }

    @Test(groups = "Smoke Tests")
    public void clickLogoutButton(){
      String signInText = new OrderConfirmationPage(getDriver())
              .clicksSignOutButton()
              .getSignInText();
        new Assertions().assertEqualsString(signInText,
                new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getSignInText(),
                "assert 1 error message");
        new Assertions().assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void quitDriver(){
        tearDown();
    }
}