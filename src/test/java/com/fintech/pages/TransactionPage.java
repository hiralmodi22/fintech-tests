package com.fintech.pages;

import com.fintech.utils.ConfigLoader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TransactionPage {
    private final WebDriver driver;

    @FindBy(id = "userId")
    private WebElement userIdInput;

    @FindBy(id = "amount")
    private WebElement amountInput;

    @FindBy(id = "type")
    private WebElement typeInput;

    @FindBy(id = "recipientId")
    private WebElement recipientIdInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "error")
    private WebElement errorMessage;

    public TransactionPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToTransactionPage(){
        driver.get(ConfigLoader.getBaseUrl() + "/transaction");
    }

    public String getPageTitle(){
        return driver.getTitle();
    }

    public void enterUserID(String userId){
        userIdInput.sendKeys(userId);
    }

    public void enterAmount(double amount){
        amountInput.sendKeys(String.valueOf(amount));
    }

    public void enterType(String type) {
        typeInput.sendKeys(type);
    }

    public void enterRecipientId(String recipientId) {
        recipientIdInput.sendKeys(recipientId);
    }

    public void submitForm() {
        submitButton.click();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }
}