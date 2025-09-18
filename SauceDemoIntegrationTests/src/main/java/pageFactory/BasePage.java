package pageFactory;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.ByteArrayInputStream;
import java.time.Duration;
import java.util.List;
import java.util.Objects;

public class BasePage {

    WebDriver driver;
    WebDriverWait wait;
   // private final Actions actions;

    public BasePage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void waitElementUntil(WebElement webElement, WaitType type) {
        switch (type) {
            case VISIBLE:
                wait.until(ExpectedConditions.visibilityOf(webElement));
                break;
            case CLICKABLE:
                wait.until(ExpectedConditions.elementToBeClickable(webElement));
                break;
        }
    }

    public void waitUntilURL(String url) {
        wait.until(ExpectedConditions.urlToBe(url));
    }


    public void click(WebElement webElement) {
        waitElementUntil(webElement, WaitType.VISIBLE);
        webElement.click();
    }

    public void clickByIndex(List<WebElement> webElementList, int index) {
        WebElement element = webElementList.get(index);
        waitElementUntil(element, WaitType.CLICKABLE);
        webElementList.get(index).click();
    }

    public void sendKeys(WebElement webElement, String strValue) {
        waitElementUntil(webElement, WaitType.CLICKABLE);
        webElement.sendKeys(strValue);
    }

    public void selectByVisibleText(WebElement webElement, String strValue) {
        waitElementUntil(webElement, WaitType.CLICKABLE);
        Select dropdown = new Select(webElement);
        dropdown.selectByVisibleText(strValue);
    }

    public String getText(WebElement webElement) {
        waitElementUntil(webElement, WaitType.VISIBLE);
        return webElement.getText();
    }

    public String getTextByIndex(List<WebElement> webElementList, int index) {
        WebElement element = webElementList.get(index);
        waitElementUntil(element, WaitType.VISIBLE);
        return this.getText(element);
    }

    public void verifyValue(WebElement webElement, String strExpectedValue) {
        waitElementUntil(webElement, WaitType.VISIBLE);
        String actualValue = webElement.getAttribute("value");
        Assert.assertEquals(actualValue, strExpectedValue);
    }

    public void verifyText(WebElement webElement, String strExpectedValue) {
        waitElementUntil(webElement, WaitType.VISIBLE);
        String actualValue = this.getText(webElement);
        Assert.assertTrue(actualValue.contains(strExpectedValue));
    }

    public void verifyURLToBe(String expectURL) {
        this.waitUntilURL(expectURL);
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectURL);
    }

    public void verifyCompareValues(String actualValue, String expectedValue) {
        Assert.assertEquals(actualValue, expectedValue);
    }

    public enum WaitType {
        VISIBLE,
        CLICKABLE,
        URL
    }
}


