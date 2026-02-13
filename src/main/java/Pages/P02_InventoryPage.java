package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class P02_InventoryPage {

    WebDriver driver;

    //InventoryPage class → contains locators and methods for the inventory page.

    // Locators
    private By appLogoLoc = By.className("app_logo");
    final private By cartIconLoc = By.className("shopping_cart_link");
    final private By productsLoc = By.className("inventory_item");

    //Constructor
    public P02_InventoryPage(WebDriver x)
    {
        this.driver = x ;
    }

    //Functions

    //1. Verifying that the page title is "Swag Labs" and Logo "Swag Labs" is displayed:
    public boolean isLogoDisplayed()
    {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(appLogoLoc))
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getBrowserTitle()
    {
        return driver.getTitle();
    }

    //2. Verifying that the cart icon is displayed:
    public boolean isCartIconDisplayed()
    {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(cartIconLoc))
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    //3. Verifying that there are 6 products displayed on the Inventory page:
    public int getNumOfProducts()
    {
        List<WebElement> products = driver.findElements(productsLoc);
        return products.size();
    }

}
