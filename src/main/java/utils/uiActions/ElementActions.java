package utils.uiActions;

import io.qameta.allure.Step;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.pages.HomePage;

import static utils.logs.log4j.error;
import static utils.logs.log4j.info;

public class ElementActions {

    @Step("click element for {element}")
    public void Click(WebElement element) {
        element.click();
        info("clicked on element: ", element.toString());
    }

    @Step("SendKeys With data: {data} for element: {element} ")
    public void SendKeys(WebElement element, String data) {
        element.sendKeys(data);
        info("sent data: ", data," in element: ",element.toString());
    }

    @Step("click enter by sendKeys for element: {element} ")
    public void clickEnterBySendKeys(WebElement element) {
        element.sendKeys(Keys.ENTER);
        info("click enter by sendKeys for element :",element.toString());
    }

    @Step("select All by sendKeys for element: {element} ")
    public void selectAllByKeys(WebElement element){

        element.sendKeys(Keys.CONTROL + "a");
        info("select all by sendKeys for element: ",element.toString());
    }

    @Step("delete All by sendKeys for element: {element} ")
    public void deleteByKeys(WebElement element){
        element.sendKeys(Keys.DELETE);
        info("delete all by sendKeys for element :",element.toString());
    }

    @Step(" get title method ")
    public String getTitle(WebDriver driver){
        String title = driver.getTitle();
        info("got page title: ",title);
        return title;
    }

    @Step("get text using getText for element : {element}")
    public String getText(WebElement element) {
        String text = element.getText();
        info("got text: ",text," from element: ",element.toString());
        return text;
    }

    @Step("getAttribute text for element: {element} using attributeKey : {data}")
    public String getAttribute(WebElement element, String data) {

        String text =  element.getAttribute(data);
        info("got attribute used key:", data," from element :",element.toString(),"the output text:",text);
        return text;
    }

    @Step("check displayed using isDisplayed for element : {element}")
    public boolean isDisplayed(WebElement element) {

        boolean displayed = element.isDisplayed();
        info("element is displayed on:",element.toString());
        return displayed;
    }

    @Step("get current url ")
    public String getCurrentUrl(WebDriver driver){
        String url = driver.getCurrentUrl();
        info("got the current URL:",url);
        return  url;
    }

    @Step(" open Test Store site home page url : {Url} ")
    public HomePage websiteNavigation(WebDriver driver, String Url){
        driver.navigate().to(Url);
        info("navigated to the URL :", Url);
        return new HomePage(driver);
    }

    @Step("return back to the previous page")
    public void returnBack(WebDriver driver){
        driver.navigate().back();
        info("returned back to the previous page");
    }

}
