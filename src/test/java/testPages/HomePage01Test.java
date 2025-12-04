package testPages;

import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.pojo.DataHelperMethods;
import utils.uiActions.ElementActions;
import validations.Assertions;

import static utils.driverFactory.DriverManager.*;

public class HomePage01Test {

    @Parameters({"URL","BrowserName"})
    @BeforeMethod(alwaysRun = true)
    public void openBrowser(String Url, String browserName, ITestContext context){
        createDriver(browserName,context);
        new ElementActions().websiteNavigation(getDriver(), Url);
    }

    @Test(groups = "Smoke Tests")
    public void getWebsiteTitle(){
      String title =  new ElementActions()
              .getTitle(getDriver());
        new Assertions().assertEqualsString(title,
              new DataHelperMethods()
                      .getHomePageData()
                      .getFirst()
                      .getWebsiteTitle()
              ,"assert 1 error message");
        new Assertions().assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(){
        tearDown();
    }
}
