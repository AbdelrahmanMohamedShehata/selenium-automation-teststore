package utils.uiActions;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import static utils.logs.log4j.error;
import static utils.logs.log4j.info;

public class ElementWaits {

    //Explicit wait
    @Step("use explicitWaitWithByClickable by locator: {locator} for {seconds} seconds")
    public WebElement explicitWaitWithByClickable (By locator , WebDriver driver, int seconds){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        WebElement element= wait.until(ExpectedConditions.elementToBeClickable(locator));
        info("waited for:"+ seconds,"seconds for element:",element.toString(),"to be clickable");
        return element;
    }

    @Step("use explicitWaitWithByVisibility by locator: {locator} for {seconds} seconds")
    public WebElement explicitWaitWithByVisibility (By locator , WebDriver driver, int seconds){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        info("waited for:"+ seconds,"seconds for element:",element.toString(),"to be visible");
        return element;
    }

    @Step("use explicitWaitWithByCPresence for element by locator: {locator} for {seconds} seconds")
    public WebElement explicitWaitWithByPresenceForElement (By locator , WebDriver driver, int seconds){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        info("waited for:"+ seconds,"seconds for element:",element.toString(),"to be presence");
        return element;
    }

    //fluentWaits
    @Step("click element with fluent wait total seconds {totalTimeoutSeconds}, " +
            "polling by {pollingMilliseconds} for element by locator:{locator} ")
    public void clickWithFluentWait(WebDriver driver,By locator,int totalTimeoutSeconds,int pollingMilliseconds)
    {
        List<Class<? extends Throwable>> ignoredExceptions = Arrays.asList(
                NoSuchElementException.class,
                StaleElementReferenceException.class,
                ElementNotInteractableException.class,
                ElementClickInterceptedException.class
        );
        try {
            Wait<WebDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(totalTimeoutSeconds))
                    .pollingEvery(Duration.ofMillis(pollingMilliseconds))
                    .ignoreAll(ignoredExceptions);


            wait.until(driver1 -> {
                WebElement element = driver1.findElement(locator);
                if (element.isDisplayed() && element.isEnabled()) {
                    info("you can click the element now");
                    Scrolling scroll = new Scrolling();
                    scroll.ScrollingByElement(driver,element);
                    element.click();
                    info("Clicked element successfully: " + locator);
                    return true;
                }
                return false;
            });

        } catch (TimeoutException e) {
            error("failed to click element with locator: " + locator);
            throw new TimeoutException("Could not click element: " + locator + "\n error message:" +e.getMessage());
        }
    }

    @Step("got text from element with fluent wait total seconds {totalTimeoutSeconds}, " +
            "polling by {pollingMilliseconds} for element by locator:{locator} ")
    public String getTextWithFluentWait(WebDriver driver,By locator,int totalTimeoutSeconds,int pollingMilliseconds) {
        List<Class<? extends Throwable>> ignoredExceptions = Arrays.asList(
                NoSuchElementException.class,
                StaleElementReferenceException.class,
                ElementNotInteractableException.class,
                ElementClickInterceptedException.class
        );

        String text = "";
        try {
            Wait<WebDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(totalTimeoutSeconds))
                    .pollingEvery(Duration.ofMillis(pollingMilliseconds))
                    .ignoreAll(ignoredExceptions);

            wait.until(driver1 -> {
                WebElement element = driver1.findElement(locator);
                if (element.isDisplayed()) {
                    info("you can get the element now");
                    Scrolling scroll = new Scrolling();
                    scroll.ScrollingByElement(driver,element);
                    return element.getText();
                }
                return false;
            });

        } catch (RuntimeException e) {
            error("failed to get text element with locator: " + locator);
            throw new TimeoutException("Could not get text from element: " + locator + "\n error message:" + e.getMessage());
        }
        return text;
    }
}
