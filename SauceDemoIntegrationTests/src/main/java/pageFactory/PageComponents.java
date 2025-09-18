package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PageComponents extends BasePage{

    @FindBy(className = "bm-burger-button")
    private WebElement burgerButton;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCartButton;

    @FindBy(className = "bm-menu")
    private WebElement sideBarMenu;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutButton;

    public PageComponents(WebDriver driver) {
        super(driver);
    }

    public void clickBurgerButton() {
        click(burgerButton);
    }

    public ShoppingCartPage clickShoppingCartButton() {
        click(shoppingCartButton);
        return new ShoppingCartPage(driver);
    }

    private void waitUntilSidebarVisible() {
       waitElementUntil(sideBarMenu, WaitType.VISIBLE);
    }

    public void clickLogoutButton() {
        waitUntilSidebarVisible();
        click(logoutButton);
    }
}
