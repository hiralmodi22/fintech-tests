package com.fintech.tests.UI;

import com.fintech.pages.TransactionPage;
import com.fintech.utils.TestDataFactory;
import org.testng.annotations.Test;

import java.util.Map;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class TransactionUiTests extends BaseUiTest {

    @Test
    public void testTransactionFlow(){
        TransactionPage transactionPage = new TransactionPage(driver);
        transactionPage.navigateToTransactionPage();
        String pageTitle = transactionPage.getPageTitle();
        assertTrue(pageTitle.contains("transaction"), "Transaction Page not loaded");

        Map<String , Object> transactionData = TestDataFactory.getTransactionData().build();

        transactionPage.enterUserID((String) transactionData.get("userId"));
        transactionPage.enterAmount((Double) transactionData.get("amount"));
        transactionPage.enterType((String) transactionData.get("type"));
        transactionPage.enterRecipientId((String) transactionData.get("recipientId"));

        transactionPage.submitForm();

        assertTrue(driver.getTitle().contains("Created-Transaction"), "Transaction created failed"); //placeholder for the page title
        attachLog("Transaction flow successful for user with id: " + transactionData.get("userId"));
    }

    @Test
    public void testTransactionError(){
        TransactionPage transactionPage = new TransactionPage(driver);

        transactionPage.navigateToTransactionPage();
        String pageTitle = transactionPage.getPageTitle();
        assertTrue(pageTitle.contains("transaction"), "Transaction Page not loaded");

        transactionPage.enterUserID("");
        transactionPage.enterAmount(0.0);
        transactionPage.enterType("transfer");
        transactionPage.enterRecipientId("456");

        transactionPage.submitForm();

        assertEquals(transactionPage.getErrorMessage(), "Error: Invalid input");
        attachLog("Transaction flow error successful with no user id");

    }
}