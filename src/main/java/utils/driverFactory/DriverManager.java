package utils.driverFactory;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;

import static utils.driverFactory.BrowserManager.getBrowser;
import static utils.logs.log4j.info;

public class DriverManager {
    private static final ThreadLocal<WebDriver> threadLocal =  new ThreadLocal<>();

    private DriverManager() {}

    public static WebDriver getDriver ()
    {
        return threadLocal.get();
    }

    public static void setDriver(WebDriver driver)
    {
        threadLocal.set(driver);
    }

    public static void removeDriver()
    {
        threadLocal.remove();
    }

    @Step("create driver instance : {browserName}")
    public static void createDriver(String browserName, ITestContext context)
    {
        WebDriver driver = getBrowser(browserName);
        info("Driver initialized on the browser: "+ browserName);
        setDriver(driver);

        context.setAttribute("driver", driver);
        context.setAttribute("browserName", browserName);

    }

    @Step("TearDown driver")
    public static void tearDown()
    {
        getDriver().quit();
        removeDriver();
        info("closed the driver successfully");
    }
}
