package com.fintech.pages;

import com.fintech.utils.ConfigLoader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class UserRegistrationPage{
    private WebDriver driver;

    @FindBy(id = "name")
    private WebElement nameInput;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "accountType")
    private WebElement accountTypeInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "error")
    private WebElement errorMessage;

    public UserRegistrationPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToUserRegistrationPage(){
        driver.get(ConfigLoader.getBaseUrl() + "/user-registration");
    }

    public String getPageTitle(){
        return driver.getTitle();
    }

    public void enterName(String name){
        nameInput.sendKeys(name);
    }

    public void enterEmail(String email){
        emailInput.sendKeys(email);
    }

    public void enterAccountType(String accountType){
        accountTypeInput.sendKeys(accountType);
    }

    public void submitForm(){
        submitButton.click();
    }

    public String getErrorMessage(){
        return errorMessage.getText();
    }
}