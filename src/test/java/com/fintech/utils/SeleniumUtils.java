package com.fintech.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.output.ClosedOutputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;


public class SeleniumUtils {

    private static final Logger logger = LogManager.getLogger(SeleniumUtils.class);
    private static WebDriver driver;

    public static WebDriver getDriver(){
        if (driver == null){
            try {
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--headless");
                driver = new ChromeDriver(options);
                driver.manage().window().maximize();
                logger.info("WebDriver initialized successfully");
            } catch (Exception e){
                logger.error("Failed to initialize WebDriver: " + e.getMessage(), e);
                driver = null;
            }
        }
        return driver;
    }

    public static void quitDriver(){
        if (driver != null){
           driver.quit();
           driver = null;
           logger.info("WebDriver quit successfully");
        }
    }

    public static void takeScreenshot(WebDriver driver, String testName){
        if (driver != null){
            try {
                File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                Files.createDirectories(Paths.get("target/screenshots"));
                Files.copy(src.toPath(), Paths.get("target/screenshots/" + testName + ".png"));
                logger.info("Screenshot taken for failed test: " + testName);
            } catch (IOException e) {
                logger.error("Failed to take screenshot", e);
            }
        } else {
            logger.warn("Cannot take screenshot; driver is null");
        }

    }
}