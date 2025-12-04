package utils.screenShots;

import io.qameta.allure.Step;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import static utils.logs.log4j.error;
import static utils.logs.log4j.info;

public class ScreenShot {


    @Step("take screen shot for a file name: {fileName} , browser name: {browserName}")
    public static void takeScreenShotAsFile(WebDriver driver,String browserName,String fileName)
    {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filePath = "test-results/Screenshots-results/" +browserName+ "/" + fileName +"("+timestamp+")" +".png";
        String threadId = String.valueOf(Thread.currentThread().threadId());
        try {
            FileUtils.copyFile(src, new File(filePath));
            info("screenshot saved in: ", filePath);
        }
        catch(Exception e)
        {
            error("failed to save screenshot in:",filePath,", current Thread:",threadId,", exception message:",e.getMessage());
        }
    }

}
