package testPages;

import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.pages.LoginPage;
import utils.pojo.DataHelperMethods;
import utils.uiActions.ElementActions;
import validations.Assertions;
import static utils.driverFactory.DriverManager.*;

public class LoginPage02Test {

    @Parameters({"URL","BrowserName"})
    @BeforeMethod(alwaysRun = true)
    public void openBrowser(String Url, String browserName, ITestContext context){
       createDriver(browserName,context);
       new ElementActions()
               .websiteNavigation(getDriver(),Url)
               .clicksignInButton();
   }

   @Test(groups = "Smoke Tests")
   public void loginSuccessfully(){
     String userText = new LoginPage(getDriver())
               .enterLoginEmail(new DataHelperMethods()
                     .getLoginPageData()
                     .getFirst()
                     .getValidEmail())
               .enterLoginPassword(new DataHelperMethods()
                       .getLoginPageData()
                       .getFirst()
                       .getPassword())
               .clickLoginButtonWithoutErrorMsg()
               .getUsernameText();
       new Assertions().assertEqualsString(userText,
               new DataHelperMethods()
                       .getLoginPageData()
                       .getFirst()
                       .getUserNameText(),
             "assert 1 error message");
       new Assertions().assertAll();
   }

    @Test
    public void loginWithInvalidEmail(){
        String IncorrectLoginMsg = new LoginPage(getDriver())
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
        new Assertions().assertEqualsString(IncorrectLoginMsg,
                new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getIncorrectLoginMessage()
                ,"assert 2 error message");
        new Assertions().assertAll();
    }

    @Test
    public void clickForgotPassword(){
        String forgotPasswordText = new LoginPage(getDriver())
                .clickForgottenPasswordButton()
                .getForgotPasswordText();
        new Assertions().assertEqualsString(forgotPasswordText,
                new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getForgotPasswordMessage(),
                "assert 3 error message");
        new Assertions().assertAll();
    }

    @Test(groups = "Smoke Tests")
    public void logoutSuccessfully(){
        String signInText = new LoginPage(getDriver())
                .enterLoginEmail(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getValidEmail())
                .enterLoginPassword(new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getPassword())
                .clickLoginButtonWithoutErrorMsg()
                .clickLogoutButton()
                .getSignInText();
        new Assertions().assertEqualsString(signInText,
                new DataHelperMethods()
                        .getLoginPageData()
                        .getFirst()
                        .getSignInText(),
                "assert 4 error message");
        new Assertions().assertAll();
    }

   @AfterMethod(alwaysRun = true)
    public void quitBrowser(){
       tearDown();
   }

}


// to run mvn cmd >> mvn clean test -DsuiteXmlFile=smoke_tests.xml  here put the name of xml file  >> command prompt
// that depends on this on pom.xml file >>  <suiteXmlFile>TestStore/smoke_tests.xml</suiteXmlFile>
// allure serve path (test-results/allure-results)