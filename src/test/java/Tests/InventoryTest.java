package Tests;

import Base.BaseTest;
import Pages.P02_InventoryPage;
import Utilities.DataDriven;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({testNGListeners.testClass.class})

public class InventoryTest extends BaseTest {

    @Test
    public void verifyInventoryPageElements() {

        JSONObject testData = DataDriven.getTestData();
        JSONObject validLogin = (JSONObject) testData.get("validLogin");

        P02_InventoryPage IP = new P02_InventoryPage(driver);

        // Login first using helper
        loginAs(validLogin);

        // Assertions
        Assert.assertEquals(IP.getBrowserTitle(), "Swag Labs");
        Assert.assertTrue(IP.isLogoDisplayed());
        Assert.assertTrue(IP.isCartIconDisplayed());
        Assert.assertEquals(IP.getNumOfProducts(), 6);
    }

}