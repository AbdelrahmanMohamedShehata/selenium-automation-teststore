package testPages;

import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.pages.ProductPage;
import utils.pojo.DataHelperMethods;
import utils.uiActions.ElementActions;
import validations.Assertions;
import static utils.driverFactory.DriverManager.*;

public class ProductPage04Test {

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
                .clickMugProduct();
    }

    @Test(groups = "Smoke Tests")
    public void addProductToCartSuccessfully(){
     String quantity = new ProductPage(getDriver())
             .clearQuantityField()
                .enterQuantityField(new DataHelperMethods()
                        .getProductPageData()
                        .getFirst()
                        .getQuantity1())
                .clickAddToCartButton()
                .getQuantityNumberText().split(":")[1].trim();
        new Assertions().assertEqualsString(quantity,
                new DataHelperMethods().getProductPageData().getFirst().getQuantity1(),
             "assert 1 error message");
        new Assertions().assertAll();
    }

    @Test
    public void addProductToCartWithFloatQuantity(){
        String quantity = new ProductPage(getDriver())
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
                "assert 2 error message");
        new Assertions().assertAll();
    }

    @Test
    public void addProductToCartWithZeroQuantity(){
        String quantity = new ProductPage(getDriver())
                .clearQuantityField()
                .enterQuantityField(new DataHelperMethods()
                        .getProductPageData()
                        .getFirst()
                        .getQuantity3())
                .clickAddToCartButton()
                .getQuantityNumberText().split(":")[1].trim();
        new Assertions().assertEqualsString(quantity,
                new DataHelperMethods().getProductPageData().getFirst().getQuantity4(),
                "assert 3 error message");
        new Assertions().assertAll();
    }

    @Test
    public void addProductToCartWithNegativeQuantity(){
        String quantity = new ProductPage(getDriver())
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
                "assert 4 error message");
        new Assertions().assertAll();
    }

    @Test
    public void addProductToCartWithTextQuantity(){
        String quantity = new ProductPage(getDriver())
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
                "assert 5 error message");
        new Assertions().assertAll();
    }


    @AfterMethod(alwaysRun = true)
    public void quitBrowser(){
        tearDown();
    }
}
