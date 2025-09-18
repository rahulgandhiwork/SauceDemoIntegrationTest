import base.WebDriverFactory;
import jdk.jfr.Description;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public abstract class BaseTest {
    public WebDriver driver;
    public String testDataLocation = "src/test/java/testData/" ;

    @BeforeMethod
    @Description("Browser start up")
    @Parameters("browser")
    public void setDriver(String browser) {
        driver = new WebDriverFactory().createInstance(browser);
        driver.manage().window().maximize();
    }

    @AfterMethod
    @Description("Browser tear down")
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }
}