package utils.uiActions;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import static utils.logs.log4j.info;

public class SelectElements {

    // Select By Visible Text

    @Step("select by select class for element : {element} by value : {text}")
    public void selectByVisibleText(WebElement element , String text){
        Select select = new Select(element);
        select.selectByVisibleText(text);
        info("select text by value :",text," on element:", element.toString());
    }

}
