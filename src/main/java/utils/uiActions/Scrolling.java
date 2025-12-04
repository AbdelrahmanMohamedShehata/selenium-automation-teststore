package utils.uiActions;

import io.qameta.allure.Step;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static utils.logs.log4j.info;

public class Scrolling {

    // scroll by element

    @Step("scroll by javascript executor for element : {element}")
    public void ScrollingByElement(WebDriver driver, WebElement element){
        JavascriptExecutor jsE = (JavascriptExecutor)driver;
        jsE.executeScript("arguments[0].scrollIntoView();",element);
        info("scrolled to the element:", element.toString());
    }

}
