package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P01_LoginPage {

    WebDriver driver;

    //LoginPage class → contains locators and methods related to the login page.

    // Locators

    final private By usernameLoc = By.id("user-name");
    final private By passwordLoc = By.id("password");
    final private By loginBtnLoc = By.id("login-button");
    final private By errorMsgLoc = By.xpath("//h3[@data-test='error']");


    //Constructor

    public P01_LoginPage(WebDriver x)
    {

        this.driver = x ;

    }


    //Functions

    public void enterUsername(String username)
    {

        //clear(): it ensures the username field is empty before entering new text which makes the test more reliable.
        driver.findElement(usernameLoc).clear();
        driver.findElement(usernameLoc).sendKeys(username);

    }

    public void enterPassword(String password)
    {

        driver.findElement(passwordLoc).clear();
        driver.findElement(passwordLoc).sendKeys(password);

    }

    public void clickLoginBtn()
    {

        driver.findElement(loginBtnLoc).click();

    }

    public String getErrorMessage()
    {

        //"Try catch" here makes the method safe to call regardless of whether the error message is shown or not.
        //So that we can then assert on the returned string without worrying about exceptions breaking the test.

        try {
            return driver.findElement(errorMsgLoc).getText();
        } catch (Exception e) {
            return "";
        }

    }


}
