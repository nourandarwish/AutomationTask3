package testNGListeners;

import Base.BaseTest;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.*;

public class testClass implements IInvokedMethodListener, ITestListener, IExecutionListener {

    // IInvokedMethodListener: logs start and end of each test or configuration method
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult){
        if(method.isTestMethod()) { //Only test methods
            System.out.println(method.getTestMethod().getMethodName() + " started");
        } else if (method.isConfigurationMethod()){ //BeforeMethod, AfterMethod
            System.out.println(method.getTestMethod().getMethodName() + " BeforeMethod started");
        }
    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult){
        if(method.isTestMethod()) {
            System.out.println(method.getTestMethod().getMethodName() + " ended");
        } else if (method.isConfigurationMethod()){
            System.out.println(method.getTestMethod().getMethodName() + " AfterMethod ended");
        }
    }

    // ITestListener: logs test status and captures screenshot on failure
    public void onTestSuccess(ITestResult result) {
        System.out.println(result.getMethod().getMethodName() + " passed");
    }

    public void onTestFailure(ITestResult result) {
        System.out.println(result.getMethod().getMethodName() + " failed");

    }

    public void onTestSkipped(ITestResult result) {
        System.out.println(result.getMethod().getMethodName() + " skipped");
    }

    // IExecutionListener: logs suite execution
    public void onExecutionStart() {
        System.out.println("Execution of test suite started");
    }

    public void onExecutionFinish() {
        System.out.println("Execution of test suite ended");
    }

}
