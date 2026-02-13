package Tests;

import Base.BaseTest;
import Pages.P01_LoginPage;
import Utilities.DataDriven;
import io.qameta.allure.*;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({testNGListeners.testClass.class})


public class LoginTest extends BaseTest {

    @Test
    @Description("Verify successful login with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Epic("Login Feature")
    @Feature("Valid Login")
    public void verifySuccessfulLogin()
    {
        JSONObject testData = DataDriven.getTestData();
        JSONObject validLogin = (JSONObject) testData.get("validLogin");

        loginAs(validLogin);

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        Assert.assertEquals(driver.getCurrentUrl(), Constants.INVENTORY_PAGE); //This gives clearer feedback if the test fails.
    }

    @Test
    @Description("Verify login fails with invalid credentials")
    @Severity(SeverityLevel.NORMAL)
    @Epic("Login Feature")
    @Feature("Invalid Login")
    public void verifyInvalidLogin()
    {
        JSONObject testData = DataDriven.getTestData();
        JSONObject invalidLogin = (JSONObject) testData.get("invalidLogin");
        JSONObject errors = (JSONObject) testData.get("errorMessages");

        P01_LoginPage LP = new P01_LoginPage(driver);

        LP.enterUsername(invalidLogin.get("username").toString());
        LP.enterPassword(invalidLogin.get("password").toString());
        LP.clickLoginBtn();

        //Fully JSON-driven error assertion
        Assert.assertTrue(LP.getErrorMessage().contains(errors.get("invalidLogin").toString()));
    }

    @Test
    public void verifyLoginWithoutPassword()
    {
        JSONObject testData = DataDriven.getTestData();
        JSONObject validLogin = (JSONObject) testData.get("validLogin");
        JSONObject errors = (JSONObject) testData.get("errorMessages");

        P01_LoginPage LP = new P01_LoginPage(driver);

        LP.enterUsername(validLogin.get("username").toString());
        LP.clickLoginBtn();

        Assert.assertTrue(LP.getErrorMessage().contains(errors.get("emptyPassword").toString()));
    }

}