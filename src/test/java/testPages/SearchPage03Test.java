package testPages;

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

public class SearchPage03Test {

    @Parameters({"URL","BrowserName"})
    @BeforeMethod(alwaysRun = true)
    public void openBrowser(String Url, String browserName, ITestContext context){
        createDriver(browserName,context);
        new ElementActions().websiteNavigation(getDriver(), Url);
    }

    @Test(groups = "Smoke Tests")
    public void SearchWithValidKey(){
     boolean isDisplayed = new ElementActions()
             .isDisplayed(new HomePage(getDriver())
                     .enterSearchField(new DataHelperMethods()
                     .getSearchKeysData()
                             .getFirst()
                             .getSearchKey1())
                                 .clickSearchButton()
                                 .notebookProduct());
        new Assertions().assertTrueBoolean(isDisplayed,"assert 1 error Message");
        new Assertions().assertAll();
    }

    @Test
    public void SearchWithInvalidKey(){
       String text = new HomePage(getDriver())
               .enterSearchField(new DataHelperMethods()
                       .getSearchKeysData()
                       .getFirst()
                       .getSearchKey3())
               .clickSearchButton()
               .getSearchNoResults();
        new Assertions().assertEqualsString(text,
               new DataHelperMethods()
                       .getSearchResultsMessages()
                       .getFirst()
                       .getNoResultsMessage(),
               "assert 2 error message");
        new Assertions().assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void quitDriver(){
        tearDown();
    }
}
