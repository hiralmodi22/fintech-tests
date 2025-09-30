package com.fintech.utils;

import io.qameta.allure.Attachment;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

import static io.restassured.RestAssured.filters;
import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class ApiUtils {

    private static final Logger logger = LogManager.getLogger(ApiUtils.class);

    @Attachment(value = "API Response", type = "text/plain")
    private static String attachLog(String logMessage) {
        return logMessage;
    }

    public static Response postRequest(String endpoint, Object body){
        Response response = given()
                .header("X-API_KEY", ConfigLoader.getApiKey())
                .contentType("application/json")
                .body(body)
                .post(ConfigLoader.getBaseUrl() + endpoint);
        logger.info("API Response for Post request: " + response.asString());
        attachLog("API Response for Post request: " + response);
        return response;
    }

    public static Response getRequest(String endpoint){
        Response response = given()
                .header("X-API_KEY", ConfigLoader.getApiKey())
                .get(ConfigLoader.getBaseUrl() + endpoint);
        logger.info("API Response for Get request: " + response.asString());
        attachLog("API Response for Get request: " + response);
        return response;
    }

    public static Response putRequest(String endpoint, Object body){
        Response response = given()
                .header("X-API-KEY" , ConfigLoader.getApiKey())
                .contentType("application/json")
                .body(body)
                .put(ConfigLoader.getBaseUrl() + endpoint);
        logger.info("API Response for Put request: " + response.asString());
        attachLog("API Response for Put request: " + response);
        return response;
    }

    public static Response deleteRequest(String endpoint) {
        Response response = given()
                .header("X-API-KEY", ConfigLoader.getApiKey())
                .delete(ConfigLoader.getBaseUrl() + endpoint);
        logger.info("API Response for delete request: " + response.asString());
        attachLog("API Response for delete request: " + response);
        return response;
    }

    public static String createUser(Map<String, Object> userData){
        Response response = postRequest("/api/users", userData);
        assertEquals(response.getStatusCode(), 200, "User creation failed");
        logger.info("User created with user id: " + userData.get("userId"));
        return (String) userData.get("userId");
    }

    public static String createTransaction(Map<String, Object> transactionData) {
        Response response = postRequest("/api/transactions", transactionData);
        assertEquals(response.getStatusCode(), 200, "Transaction creation failed");
        logger.info("Transaction created for user id: " + transactionData.get("userId"));
        return (String) transactionData.get("userId");
    }

}