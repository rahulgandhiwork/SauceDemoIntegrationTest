import base.JsonReader;
import jdk.jfr.Description;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import pageFactory.LoginPage;
import pageFactory.ProductsInventoryPage;

public class LoginTest extends BaseTest{

    @Test
    @Description("Validate the valid users navigates to the products page when logged in")
    public void testValidUserLogin_Logout() {
        JsonReader readDataTestCase = new JsonReader(testDataLocation + "LoginDetails.json");
        JSONObject testCaseData = readDataTestCase.getJsonObject();

        String[] userNames = ((String) testCaseData.get("validUsername")).split(",");
        String  password = (String) testCaseData.get("password");

        String title = (String) testCaseData.get("titlePage");

        for (String userName : userNames) {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.goTo();
            loginPage.login(userName, password);
            ProductsInventoryPage productsPage = new ProductsInventoryPage(driver);
            productsPage.verifyCurrentPage(title);

            productsPage.getHeaderComponent().clickBurgerButton();
            productsPage.getSideBarMenu().clickLogoutButton();
            loginPage.verifyLoginURL();
        }
    }

    @Test
    @Description("Validate the invalid users is not logged in")
    public void testInvalidUserLogin() {
        JsonReader readDataTestCase = new JsonReader(testDataLocation + "LoginDetails.json");
        JSONObject dataTestCase = readDataTestCase.getJsonObject();

        String invalidUserName = ((String) dataTestCase.get("invalidUsername"));
        String  password = (String) dataTestCase.get("password");


        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login(invalidUserName, password);
        loginPage.clickButtonSubmit();
        loginPage.verifyValidationMessage((String) dataTestCase.get("validationMessage"));
    }

    @Test
    @Description("Validate the empty username error message")
    public void testEmptyUserNameError() {
        JsonReader readDataTestCase = new JsonReader(testDataLocation + "LoginDetails.json");
        JSONObject dataTestCase = readDataTestCase.getJsonObject();

        String  password = (String) dataTestCase.get("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login("", password);
        loginPage.clickButtonSubmit();
        loginPage.verifyValidationMessage("Username is required");
    }

    @Test
    @Description("Validate the empty password error message")
    public void testEmptyPasswordError() {
        JsonReader readDataTestCase = new JsonReader(testDataLocation + "LoginDetails.json");
        JSONObject dataTestCase = readDataTestCase.getJsonObject();

        String invalidUserName = ((String) dataTestCase.get("invalidUsername"));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login(invalidUserName, "");
        loginPage.clickButtonSubmit();
        loginPage.verifyValidationMessage("Password is required");
    }

    @Test
    @Description("Validate the error message on empty user name and password")
    public void testEmptyUserAndPasswordError() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login("", "");
        loginPage.clickButtonSubmit();
        loginPage.verifyValidationMessage("Username is required");
    }
}
