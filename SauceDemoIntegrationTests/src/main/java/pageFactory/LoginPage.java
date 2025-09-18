package pageFactory;

import base.App;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

    private final String url = App.BASE_URL;

    @FindBy(id = "user-name")
    private WebElement inputUser;

    @FindBy(id = "password")
    private WebElement inputPassword;

    @FindBy(id = "login-button")
    private WebElement buttonSubmit;

    @FindBy(css = ".error-message-container.error")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void goTo() {
        driver.navigate().to(this.url);
    }

    public void enterUsername(String username) {
        sendKeys(inputUser, username);
    }

    public void enterPassword(String password) {
        sendKeys(inputPassword, password);
    }

    public void verifyUsername(String expectedUsername) {
        verifyValue(inputUser, expectedUsername);
    }

    public void verifyPassword(String expectedPassword) {
        verifyValue(inputPassword, expectedPassword);
    }

    public ProductsInventoryPage clickButtonSubmit() {
        click(buttonSubmit);
        return new ProductsInventoryPage(driver);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickButtonSubmit();
    }

    public void verifyValidationMessage(String validationMessage) {
        verifyText(errorMessage, validationMessage);
    }

    public void verifyLoginURL() {
        verifyURLToBe(this.url);
    }
}
