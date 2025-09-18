import base.JsonReader;
import jdk.jfr.Description;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import pageFactory.LoginPage;
import pageFactory.ProductsInventoryPage;
import pageFactory.CheckOutInfoPage;
import pageFactory.CheckOutFinishPage;
import pageFactory.ShoppingCartPage;

public class CheckoutTest extends BaseTest {

    @Test
    @Description("Verify the user navigates to the checkout page after products added to cart")
    public void testCheckOutPage() {

        JsonReader readDataTestCase = new JsonReader(testDataLocation + "CheckoutDetails.json");
        JSONObject testCaseData = readDataTestCase.getJsonObject();

        String  userName = (String) testCaseData.get("username");
        String  password = (String) testCaseData.get("password");

        JSONObject dataCheckoutInformationPage = (JSONObject) testCaseData.get("checkoutInformationPage");
        JSONObject dataCheckoutCompletePage = (JSONObject) testCaseData.get("checkoutCompletePage");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login(userName, password);
        ProductsInventoryPage productsPage = new ProductsInventoryPage(driver);
        productsPage.addProducts();
        String productsAddedToCart = productsPage.getItemsAdded();

        ShoppingCartPage cartPage = productsPage.getHeaderComponent().clickShoppingCartButton();
        cartPage.verifyProductsAdded(productsAddedToCart);
        cartPage.clickCheckoutButton();

        CheckOutInfoPage checkoutInformationPage = new CheckOutInfoPage(driver);
        checkoutInformationPage.fillInformation((String) dataCheckoutInformationPage.get("firstName"), (String) dataCheckoutInformationPage.get("lastName"), (String) dataCheckoutInformationPage.get("postalCode"));
        checkoutInformationPage.clickButtonContinue();
        checkoutInformationPage.clickButtonFinish();

        CheckOutFinishPage completePage = new CheckOutFinishPage(driver);
        completePage.verifyCurrentPage((String) dataCheckoutCompletePage.get("titlePage"));
    }
}
