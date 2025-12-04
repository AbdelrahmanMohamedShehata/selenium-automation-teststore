package utils.listener;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import static utils.logs.log4j.error;
import static utils.logs.log4j.info;
import static utils.screenShots.ScreenShot.takeScreenShotAsFile;

public class Listener implements ITestListener {

        @Override
        public void onTestFailure(ITestResult result) {
            error("Method failed"+ result.getName());
            ITestContext context = result.getTestContext();
            WebDriver driver = (WebDriver) context.getAttribute("driver");
            String browserName = (String) context.getAttribute("browserName");
            takeScreenShotAsFile(driver,browserName,result.getName());

        }

        @Override
        public void onTestSkipped(ITestResult result) {
            error("Method skipped: "+ result.getName());

        }

        @Override
        public void onTestSuccess(ITestResult result) {
            info("Method passed: "+ result.getName());

        }

    @Override
    public void onTestStart(ITestResult result) {
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    }

    // Called before any tests in <test> tag in testng.xml
    @Override
    public void onStart(ITestContext context) {
    }

    // Called after all tests in <test> tag in testng.xml
    @Override
    public void onFinish(ITestContext context) {
    }
    }

