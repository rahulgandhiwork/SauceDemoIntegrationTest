import base.JsonReader;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import jdk.jfr.Description;
import pageFactory.LoginPage;
import pageFactory.ProductsInventoryPage;

import java.util.List;

public class FilterTest extends BaseTest{

    @Test
    @Description("Validate the products have been sorted by price low to high")
    public void testSortLowToHigh() {
        JsonReader readDataTestCase = new JsonReader(testDataLocation + "FilterDetails.json");
        JSONObject dataTestCase = readDataTestCase.getJsonObject();

        String  userName = (String) dataTestCase.get("username");
        String  password = (String) dataTestCase.get("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login(userName, password);
        ProductsInventoryPage productsPage = new ProductsInventoryPage(driver);

        List<String> expectedPrices = productsPage.expectedSortPriceLowToHigh();
        productsPage.sortProductsByVisibleText((String) dataTestCase.get("sortLowToHigh"));
        List<String> actualPrices = productsPage.getProductPrices();
        productsPage.verifyPricesOrdered(actualPrices, expectedPrices);
    }

    @Test
    @Description("Validate the products have been sorted by price high to low")
    public void testSortHighToLow() {
        JsonReader readDataTestCase = new JsonReader(testDataLocation + "FilterDetails.json");
        JSONObject dataTestCase = readDataTestCase.getJsonObject();

        String  userName = (String) dataTestCase.get("username");
        String  password = (String) dataTestCase.get("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login(userName, password);
        ProductsInventoryPage productsPage = new ProductsInventoryPage(driver);

        List<String> expectedPrices = productsPage.expectedSortPriceHighToLow();
        productsPage.sortProductsByVisibleText((String) dataTestCase.get("sortHighToLow"));
        List<String> actualPrices = productsPage.getProductPrices();
        productsPage.verifyPricesOrdered(actualPrices, expectedPrices);
    }

    @Test
    @Description("Validate the products have been sorted by price A to Z")
    public void testSortAToZ() {
        JsonReader readDataTestCase = new JsonReader(testDataLocation + "FilterDetails.json");
        JSONObject dataTestCase = readDataTestCase.getJsonObject();

        String  userName = (String) dataTestCase.get("username");
        String  password = (String) dataTestCase.get("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login(userName, password);
        ProductsInventoryPage productsPage = new ProductsInventoryPage(driver);

        List<String> expectedPrices = productsPage.expectedSortPriceAToZ();
        productsPage.sortProductsByVisibleText((String) dataTestCase.get("sortAToZ"));
        List<String> actualPrices = productsPage.getProductPrices();
        productsPage.verifyPricesOrdered(actualPrices, expectedPrices);
    }

    @Test
    @Description("Validate the products have been sorted by price Z to A")
    public void testSortZToA() {
        JsonReader readDataTestCase = new JsonReader(testDataLocation + "FilterDetails.json");
        JSONObject testCaseData = readDataTestCase.getJsonObject();

        String  userName = (String) testCaseData.get("username");
        String  password = (String) testCaseData.get("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login(userName, password);
        ProductsInventoryPage productsPage = new ProductsInventoryPage(driver);

        List<String> expectedPrices = productsPage.expectedSortPriceZToA();
        productsPage.sortProductsByVisibleText((String) testCaseData.get("sortZToA"));
        List<String> actualPrices = productsPage.getProductPrices();
        productsPage.verifyPricesOrdered(actualPrices, expectedPrices);
    }
}
