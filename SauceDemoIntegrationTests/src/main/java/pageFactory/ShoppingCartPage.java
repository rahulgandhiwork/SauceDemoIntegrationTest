package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.Util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ShoppingCartPage extends BasePage{
    private final Util utilities;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> itemNameList;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> itemPriceList;

    @FindBy(className = "cart_item")
    private List<WebElement> itemCartList;

    @FindBy(css = "[data-test='checkout']")
    private WebElement buttonCheckout;

    public ShoppingCartPage(WebDriver driver) {
        super(driver);
        this.utilities = new Util();
    }


    public String getCartProducts() {
        List<String> cartProductsAdded = new ArrayList<>();
        for (int i = 0; i < itemCartList.size(); i++) {
            HashMap<String, String> item = new HashMap<>();
            item.put("itemName", getTextByIndex(itemNameList, i));
            item.put("itemPrice", getTextByIndex(itemPriceList, i));
            cartProductsAdded.add(String.valueOf(item));
        }
        return utilities.listToString(cartProductsAdded);
    }

    public void verifyProductsAdded(String expectedProductsAdded) {
        String products = this.getCartProducts();
        verifyCompareValues(products, expectedProductsAdded);
    }


    public void clickCheckoutButton() {
        click(buttonCheckout);
    }

}
