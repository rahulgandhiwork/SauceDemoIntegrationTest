package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SideBarComponent extends BasePage{

    @FindBy(className = "bm-menu")
    private WebElement sideBarMenu;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutButton;

    public SideBarComponent(WebDriver driver) {
        super(driver);
    }

    private void waitUntilSidebarVisible() {
       waitElementUntil(sideBarMenu, WaitType.VISIBLE);
    }


    public void clickLogoutButton() {
        waitUntilSidebarVisible();
        click(logoutButton);
    }
}
