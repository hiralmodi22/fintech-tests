package com.fintech.tests.API;

import com.fintech.utils.ApiUtils;
import com.fintech.utils.ConfigLoader;
import com.fintech.utils.TestDataFactory;
import io.qameta.allure.Attachment;
import io.restassured.response.Response;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.*;

public class TransactionApiTests {

    private String userId;

    @Attachment(value = "Environment Details", type = "text/plain")
    private static String attachEnvironmentDetails() {
        String env = System.getProperty("env", "dev");
        String baseUrl = ConfigLoader.getBaseUrl();
        return String.format("Environment: %s\nBase URL: %s\nTimestamp: %s", env, baseUrl, new java.util.Date());
    }

    @Attachment(value = "Transaction API tests", type = "text/plain")
    public static String attachLog(String logMessage) {
        return logMessage;
    }

    @BeforeMethod
    public void setUp(){
        attachEnvironmentDetails();
    }

    @AfterMethod
    public void tearDown(){
        attachLog("Transaction Api tear down");
        if(userId != null){
            Response deleteResponse = ApiUtils.deleteRequest("/api/transactions/" + userId);
            assertEquals(deleteResponse.statusCode(), 200, "Transaction deletion failed");
        }
    }

    @Test
    public void testCreateTransaction(){
        attachLog("API test to verify create transaction");
        Map<String, Object> transactionData = TestDataFactory.getTransactionData().build();
        userId = (String) transactionData.get("userId");
        Response response = ApiUtils.postRequest("/api/transactions", transactionData);
        assertEquals(response.getStatusCode(), 200, "Create transaction failed");
        assertEquals(response.jsonPath().getDouble("amount"), 100.50, "Transaction amount is incorrect");
    }

    @Test
    public void testGetTransactions(){
        attachLog("API test to verify get transaction");
        // create transaction
        Map<String, Object> transactionData = TestDataFactory.getTransactionData().build();
        userId = ApiUtils.createTransaction(transactionData);

        Response response = ApiUtils.getRequest("/api/transactions/" + userId);
        assertEquals(response.getStatusCode(), 200, "Get transaction failed");
        assertFalse(response.jsonPath().getList("transactions").isEmpty(), "Transaction list is empty");
    }

    @Test
    public void testUpdateTransaction(){
        attachLog("API test to verify update transaction");
        // create transaction
        Map<String, Object> transactionData = TestDataFactory.getTransactionData().build();
        userId = ApiUtils.createTransaction(transactionData);

        Map<String, Object> updatedTransactionData = TestDataFactory.getTransactionData()
                .amount(200.50)
                .build();
        Response response = ApiUtils.putRequest("/api/transactions/" + userId, updatedTransactionData);
        assertEquals(response.getStatusCode(), 200, "Update transaction failed");
        assertEquals(response.jsonPath().getDouble("amount"), 200.50, "Transaction amount not updated");
    }

    @Test
    public void testDeleteTransaction(){
        attachLog("API test to verify delete transaction");
        // create transaction
        Map<String, Object> transactionData = TestDataFactory.getTransactionData().build();
        userId = ApiUtils.createTransaction(transactionData);

        Response response = ApiUtils.deleteRequest("/api/transactions/" + userId);
        assertEquals(response.statusCode(), 200, "Transaction deletion failed");
    }

    @Test
    public void testInvalidTransactionCreation(){
        attachLog("API test to verify create transaction with invalid data");
        Map<String, Object> invalidTransactionData = TestDataFactory.getTransactionData()
                .type("")
                .build();
        userId = (String) invalidTransactionData.get("userId");
        Response response = ApiUtils.postRequest("/api/transactions/" + userId, invalidTransactionData);
        assertEquals(response.getStatusCode(), 400);
        assertEquals(response.jsonPath().getString("message"), "Transaction type is required");
    }

    @Test
    public void testInvalidAuthentication() {
        attachLog("API test to verify transaction endpoint with invalid auth");
        Response response = given()
                .header("X-API_KEY", "invalid_key")
                .contentType("application/json")
                .body(TestDataFactory.getTransactionData().build())
                .post(ConfigLoader.getBaseUrl() + "/api/transactions");
        assertEquals(response.getStatusCode(), 401);
        assertEquals(response.jsonPath().getString("message"), "Invalid token");
    }

    @Test
    public void testUnauthorizedAccess() {
        attachLog("API test to verify transaction endpoint without authorization");
        Response response = given()
                .header("X-API_KEY", "valid_key_without_access_to_resource")
                .contentType("application/json")
                .body(TestDataFactory.getUserData().build())
                .post(ConfigLoader.getBaseUrl() + "/api/users");
        assertEquals(response.getStatusCode(), 403);
        assertEquals(response.jsonPath().getString("message"), "You do not have permissions");
    }

}