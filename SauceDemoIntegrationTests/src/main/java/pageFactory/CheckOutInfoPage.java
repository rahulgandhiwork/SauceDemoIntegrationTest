package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckOutInfoPage extends BasePage {

    @FindBy(css = "[data-test='firstName']")
    private WebElement inputFirstName;

    @FindBy(css = "[data-test='lastName']")
    private WebElement inputLastName;

    @FindBy(css = "[data-test='postalCode']")
    private WebElement inputPostalCode;

    @FindBy(css = "[data-test='continue']")
    private WebElement buttonContinue;

    @FindBy(css = "[data-test='finish']")
    private WebElement buttonFinish;

    public CheckOutInfoPage(WebDriver driver) {
        super(driver);
    }

    public void enterFirstName(String strFirstName) {
        sendKeys(inputFirstName, strFirstName);
    }

    public void enterLastName(String strLastName) {
        sendKeys(inputLastName, strLastName);
    }

    public void enterPostalCode(String strPostalCode) {
        sendKeys(inputPostalCode, strPostalCode);
    }

    public void clickButtonContinue() {
        click(buttonContinue);
    }

    public void clickButtonFinish() {
        click(buttonFinish);
    }

    public void fillInformation(String strFirstName, String strLastName, String strPostalCode) {
        this.enterFirstName(strFirstName);
        this.enterLastName(strLastName);
        this.enterPostalCode(strPostalCode);
    }
}
