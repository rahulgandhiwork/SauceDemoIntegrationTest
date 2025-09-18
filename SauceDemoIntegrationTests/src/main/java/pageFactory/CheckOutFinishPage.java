package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckOutFinishPage extends BasePage {

        @FindBy(className = "title")
        private WebElement pageTitle;

    public CheckOutFinishPage(WebDriver driver) {
            super(driver);
        }

        public void verifyCurrentPage(String expectedTitle) {
            verifyText(pageTitle, expectedTitle);
        }
}
