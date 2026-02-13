package Base;

import Pages.P01_LoginPage;
import Utilities.DataDriven;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    //	BaseTest class → for browser setup and teardown

    protected WebDriver driver;
    //We don’t use default here because BaseTest and LoginTest are in different packages.
    //Default does not allow access across packages, even with inheritance.
    //Protected does.

    public static class Constants {
        public static final String BASE_URL = "https://www.saucedemo.com/";
        public static final String INVENTORY_PAGE = BASE_URL + "inventory.html";
    }

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get(Constants.BASE_URL);

    }

    @AfterMethod
    public void tearDown() {

        if (driver != null)
            driver.quit(); //closes the browser
        //driver.close(); //closes the current tab

    }

    //Reusable login helper method to reduce repetition
    public void loginAs(String username, String password) {
        P01_LoginPage LP = new P01_LoginPage(driver);
        LP.enterUsername(username);
        LP.enterPassword(password);
        LP.clickLoginBtn();
    }

    //Overloaded helper using JSON object for convenience
    public void loginAs(JSONObject loginObj) {
        loginAs(loginObj.get("username").toString(), loginObj.get("password").toString());
    }

}
