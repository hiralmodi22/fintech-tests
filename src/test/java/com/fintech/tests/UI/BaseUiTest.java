package com.fintech.tests.UI;

import com.fintech.utils.ConfigLoader;
import com.fintech.utils.SeleniumUtils;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import io.qameta.allure.model.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.*;

import java.util.logging.Logger;


public class BaseUiTest {
    protected WebDriver driver;
    private static final java.util.logging.Logger logger = Logger.getLogger(BaseUiTest.class.getName());

    @Attachment(value = "Environment Details", type = "text/plain")
    private static String attachEnvironmentDetails() {
        String env = System.getProperty("env", "dev");
        String baseUrl = ConfigLoader.getBaseUrl();
        return String.format("Environment: %s\nBase URL: %s\nTimestamp: %s", env, baseUrl, new java.util.Date());
    }

    @Attachment(value = "Set Up", type = "text/plain")
    public static String attachLog(String logMessage) {
        return logMessage;
    }

    @BeforeMethod
    @Step("Setting up WebDriver and navigating to login where baseUrl is loaded from ConfigLoader")
    public void setup() {
        attachEnvironmentDetails();
        try {
            SeleniumUtils.quitDriver();
            driver = SeleniumUtils.getDriver();
            logger.info("Navigating to: " + ConfigLoader.getBaseUrl() + "/login");
            driver.get(ConfigLoader.getBaseUrl() + "/login"); //this is expected to fail
            // TODO: implement login as needed
        }catch (Exception e) {
            attachLog("Setup Failed");
            logger.info("Set Up failed");
            Allure.getLifecycle().updateTestCase(result -> result.setStatus(Status.FAILED));
            throw new SkipException("Unexpected error during setup");
        }
    }

    @AfterMethod
    public void teardown(ITestResult result) {
        attachLog("Quiting driver after test");
        if (result.getStatus() == ITestResult.FAILURE) {
            SeleniumUtils.takeScreenshot(driver, result.getName());
        }
        if (driver != null) {
            driver.close();
        }
    }

    @AfterSuite
    public void quit() {
        SeleniumUtils.quitDriver();
    }
}