package pageFactory;

import com.google.common.base.Functions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.Util;

import java.util.*;
import java.util.stream.Collectors;

public class ProductsInventoryPage extends BasePage{
    private final PageComponents pageComponent;
    private final SideBarComponent sideBarMenu;
    private final Util utilities;
    private Set<Integer> indexProductsToAdd;
    private String itemsAdded;

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> itemNameList;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> itemPriceList;

    @FindBy(css = "button.btn_inventory")
    private List<WebElement> itemBtnList;

    @FindBy(css = "[data-test='product_sort_container']")
    private WebElement dropdownProductSort;

    @FindBy(className = "inventory_item")
    private List<WebElement> itemList;

    public ProductsInventoryPage(WebDriver driver) {
        super(driver);
        this.pageComponent = new PageComponents(driver);
        this.sideBarMenu = new SideBarComponent(driver);
        this.utilities = new Util();
    }

    public void verifyCurrentPage(String expectedTitlePage) {
        verifyText(pageTitle, expectedTitlePage);
    }

    public List<String> getProductPrices() {
        return itemPriceList.stream().map(price -> price.getText().substring(1)).collect(Collectors.toList());
    }

    public List<String> expectedSortPriceLowToHigh() {
        List<Double> orderedPrices = getProductPrices().stream().map(Double::parseDouble).sorted().collect(Collectors.toList());
        return orderedPrices.stream().map(Functions.toStringFunction()).collect(Collectors.toList());
    }

    public List<String> expectedSortPriceHighToLow() {
        List<Double> orderedPrices = getProductPrices().stream().map(Double::parseDouble).sorted().collect(Collectors.toList());
        return orderedPrices.stream().map(Functions.toStringFunction()).collect(Collectors.toList());
    }

    public List<String> expectedSortPriceAToZ() {
        List<Double> orderedPrices = getProductPrices().stream().map(Double::parseDouble).sorted().collect(Collectors.toList());
        return orderedPrices.stream().map(Functions.toStringFunction()).collect(Collectors.toList());
    }

    public List<String> expectedSortPriceZToA() {
        List<Double> orderedPrices = getProductPrices().stream().map(Double::parseDouble).sorted().collect(Collectors.toList());
        return orderedPrices.stream().map(Functions.toStringFunction()).collect(Collectors.toList());
    }

    public void sortProductsByVisibleText(String optionByVisibleText) {
        selectByVisibleText(dropdownProductSort, optionByVisibleText);
    }

    public void verifyPricesOrdered(List<String> actualPrices, List<String> expectedPrices) {
        String actual = utilities.listToString(actualPrices);
        String expected = utilities.listToString(expectedPrices);
       verifyCompareValues(actual, expected);
    }

    public void productsRandomToAdd() {
        int productListLength = itemList.size();
        Set<Integer> newIndexProductList = new HashSet<>();
        for (int i = 0; i < productListLength; i++) {
            newIndexProductList.add(utilities.getRandomNaturalNumber(productListLength));
        }
        this.indexProductsToAdd = newIndexProductList;
    }

    public void addProducts() {
        this.productsRandomToAdd();
        List<String> productsAdded = new ArrayList<>();
        for (int i = 0; i < indexProductsToAdd.size(); i++) {
            HashMap<String, String> item = new HashMap<>();
            item.put("itemName", getTextByIndex(itemNameList, i));
            item.put("itemPrice", getTextByIndex(itemPriceList, i));
            productsAdded.add(String.valueOf(item));
            clickByIndex(itemBtnList, i);
        }
        this.itemsAdded = utilities.listToString(productsAdded);
    }

    public void addSpecificProduct(String productName) {
        List<String> productsAdded = new ArrayList<>();
        HashMap<String, String> item = new HashMap<>();
        String reformatProductName = productName.toLowerCase();
        List<String> productListName = itemNameList.stream().map(name -> name.getText().toLowerCase()).collect(Collectors.toList());
        int indexProduct = productListName.indexOf(reformatProductName);
        item.put("itemName", getTextByIndex(itemNameList, indexProduct));
        item.put("itemPrice", getTextByIndex(itemPriceList, indexProduct));
        productsAdded.add(String.valueOf(item));
       clickByIndex(itemBtnList, indexProduct);
        this.itemsAdded = utilities.listToString(productsAdded);
    }

    public String getItemsAdded() {
        return this.itemsAdded;
    }

    public PageComponents getHeaderComponent() {
        return pageComponent;
    }

    public SideBarComponent getSideBarMenu() {
        return sideBarMenu;
    }
}
