package e2eScenarios;

import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.pages.HomePage;
import utils.pojo.DataHelperMethods;
import utils.uiActions.ElementActions;
import validations.Assertions;

import static utils.driverFactory.DriverManager.*;

public class InvalidE2EFlowTests {

    @Parameters({"URL", "BrowserName"})
    @BeforeMethod(alwaysRun = true)
    public void openBrowser(String Url, String browserName, ITestContext context) {
        createDriver(browserName,context);
        new ElementActions()
                .websiteNavigation(getDriver(), Url);
    }

    @Test
    public void invalidLoginE2E(){
        String IncorrectLoginMsg = new HomePage(getDriver())
                .clicksignInButton()
                .enterLoginEmail(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getInvalidEmail())
                .enterLoginPassword(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getPassword())
                .clickLoginButtonWithErrorMsg()
                .getIncorrectLoginMsg();
        new Assertions()
                .assertEqualsString(IncorrectLoginMsg,
                new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getIncorrectLoginMessage(),
                "assert 1 error message");
        new Assertions().assertAll();
    }

    @Test
    public void invalidSearchKeyE2E(){
        String text = new HomePage(getDriver())
                .enterSearchField(new DataHelperMethods()
                        .getSearchKeysData()
                        .getFirst()
                        .getSearchKey3())
                .clickSearchButton()
                .getSearchNoResults();
        new Assertions()
                .assertEqualsString(text,
                new DataHelperMethods()
                        .getSearchResultsMessages()
                        .getFirst()
                        .getNoResultsMessage(),
                "assert 2 error message");
        new Assertions().assertAll();
    }

    @Test
    public void addProductToCartWithFloatQuantity_e2eFlow(){
        String quantity = new HomePage(getDriver())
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
                        .getQuantity2())
                .clickAddToCartButton()
                .getQuantityNumberText().split(":")[1].trim();
        new Assertions().assertEqualsString(quantity,
                new DataHelperMethods()
                        .getProductPageData()
                        .getFirst()
                        .getQuantity1(),
                "assert 3 error message");
        new Assertions().assertAll();
    }

    @Test
    public void addProductToCartWithZeroQuantity_e2eFlow(){
        String quantity = new HomePage(getDriver())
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
                        .getQuantity3())
                .clickAddToCartButton()
                .getQuantityNumberText().split(":")[1].trim();
        new Assertions().assertEqualsString(quantity,
                new DataHelperMethods()
                        .getProductPageData()
                        .getFirst()
                        .getQuantity4(),
                "assert 4 error message");
        new Assertions().assertAll();
    }

    @Test
    public void addProductToCartWithNegativeQuantity_e2eFlow(){
        String quantity = new HomePage(getDriver())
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
                        .getQuantity5())
                .clickAddToCartButton()
                .getQuantityNumberText().split(":")[1].trim();

        new Assertions().assertEqualsString(quantity,
                new DataHelperMethods()
                        .getProductPageData()
                        .getFirst()
                        .getQuantity4(),
                "assert 5 error message");
        new Assertions().assertAll();
    }

    @Test
    public void addProductToCartWithTextQuantity_e2eFlow(){
        String quantity = new HomePage(getDriver())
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
                        .getQuantity6())
                .clickAddToCartButton()
                .getQuantityNumberText().split(":")[1].trim();

        new Assertions().assertEqualsString(quantity,
                new DataHelperMethods()
                        .getProductPageData()
                        .getFirst()
                        .getQuantity4(),
                "assert 6 error message");
        new Assertions().assertAll();
    }

    @Test
    public void updateTheCartByZeroInQuantity_e2eFlow(){
        String Text = new HomePage(getDriver())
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
                .clickDecreaseQuantityButton()
                .getEmptyCartMessage();
        new Assertions().assertNotEquals(Text,
                new DataHelperMethods()
                        .getCartPageData()
                        .getFirst()
                        .getEmptyCartMessage(),
                "assert 7 and error message should be displayed instead of removing rhe product from the cart");
        new Assertions().assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(){
        tearDown();
    }
}
