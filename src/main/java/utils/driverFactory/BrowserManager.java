package utils.driverFactory;

import org.openqa.selenium.WebDriver;

import static utils.driverFactory.BrowserOptions.*;

public class BrowserManager {

    public static WebDriver getBrowser (String browserName){
        switch (browserName.toLowerCase())
        {
            case "firefox":
                return getFirefoxOptions();
            case "edge":
                return getEdgeOptions();
            default:
                return getChromeOptions();
        }
    }
}
