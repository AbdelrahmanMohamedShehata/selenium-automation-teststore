package testPages;

import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.pages.CartPage;
import utils.pojo.DataHelperMethods;
import utils.uiActions.ElementActions;
import validations.Assertions;

import static utils.driverFactory.DriverManager.*;

public class CartPage05Test {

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
                        .getQuantity4())
                .clickAddToCartButton()
                .clickProceedToCheckoutButton();

    }

    @Test
    public void removeTheCart(){
        String Text = new CartPage(getDriver())
                .clickRemoveNoteBookFromCart()
                .getEmptyCartMessage();
        new Assertions().assertEqualsString(Text,
                new DataHelperMethods()
                        .getCartPageData()
                        .getFirst()
                        .getEmptyCartMessage(),
                "assert 1 error message");
        new Assertions().assertAll();
    }

    @Test
    public void updateTheCartByZeroInQuantity(){
        String Text = new CartPage(getDriver())
                .clickDecreaseQuantityButton()
                .getEmptyCartMessage();
        new Assertions()
                .assertNotEquals(Text
                        ,new DataHelperMethods()
                                .getCartPageData()
                                .getFirst()
                                .getEmptyCartMessage(),
      "assert 2 and error message should be displayed instead of removing rhe product from the cart");
        new Assertions().assertAll();
    }

    @Test(groups = "Smoke Tests")
    public void clickProceedToCheckoutButton(){
        String Text = new CartPage(getDriver())
                .clickCheckoutButton()
                .getSignInText();
        new Assertions()
                .assertEqualsString(Text,
                new DataHelperMethods()
                        .getCartPageData()
                        .getFirst()
                        .getSignInText(),
                "assert 3 error message");
        new Assertions().assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void quitDriver(){
        tearDown();
    }
}
