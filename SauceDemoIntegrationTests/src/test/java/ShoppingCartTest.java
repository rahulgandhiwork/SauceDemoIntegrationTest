import base.JsonReader;
import jdk.jfr.Description;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import pageFactory.LoginPage;
import pageFactory.ShoppingCartPage;
import pageFactory.ProductsInventoryPage;

public class ShoppingCartTest extends BaseTest{

    @Test
    @Description("Verify all intended items added to the shopping cart")
    public void testShoppingCartItems() {
        JsonReader readDataTestCase = new JsonReader(testDataLocation + "ShoppingCartDetails.json");
        JSONObject testCaseData = readDataTestCase.getJsonObject();

        String  userName = (String) testCaseData.get("username");
        String  password = (String) testCaseData.get("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login(userName, password);
        ProductsInventoryPage productsPage = new ProductsInventoryPage(driver);
        productsPage.addProducts();
        String productsAddedToCart = productsPage.getItemsAdded();
        ShoppingCartPage cartPage = productsPage.getHeaderComponent().clickShoppingCartButton();
        cartPage.verifyProductsAdded(productsAddedToCart);
    }

    @Test
    @Description("Verify the correct product was added to the shopping cart")
    public void testShoppingCartProduct() {
        JsonReader readDataTestCase = new JsonReader(testDataLocation + "ShoppingCartDetails.json");
        JSONObject testCaseData = readDataTestCase.getJsonObject();

        String  userName = (String) testCaseData.get("username");
        String  password = (String) testCaseData.get("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login(userName, password);
        ProductsInventoryPage productsPage = new ProductsInventoryPage(driver);
        productsPage.addSpecificProduct((String) testCaseData.get("productDetails"));
        String productsAddedToCart = productsPage.getItemsAdded();
        ShoppingCartPage cartPage = productsPage.getHeaderComponent().clickShoppingCartButton();
        cartPage.verifyProductsAdded(productsAddedToCart);
    }

}
