package com.fintech.tests.API;

import com.fintech.utils.ApiUtils;
import com.fintech.utils.ConfigLoader;
import com.fintech.utils.TestDataFactory;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import io.restassured.response.Response;
import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.testng.Assert.*;

import java.util.Map;

public class UserApiTests {

    private String userId;

    @Attachment(value = "Environment Details", type = "text/plain")
    private static String attachEnvironmentDetails() {
        String env = System.getProperty("env", "dev");
        String baseUrl = ConfigLoader.getBaseUrl();
        return String.format("Environment: %s\nBase URL: %s\nTimestamp: %s", env, baseUrl, new java.util.Date());
    }

    @Attachment(value = "User API tests", type = "text/plain")
    public static String attachLog(String logMessage) {
        return logMessage;
    }

    @BeforeMethod
    public void setUp(){
        attachEnvironmentDetails();
    }

    @AfterMethod
    public void tearDown(){
        attachLog("User Api tear down");
        if(userId != null){
            Response deleteUserResponse = ApiUtils.deleteRequest("/api/users/" + userId);
            assertEquals(deleteUserResponse.getStatusCode(), 200, "User deletion failed");
        }
    }

    @Test
    public void testCreateUser(){
        attachLog("API test to verify create user");
        Map<String, Object> userData = TestDataFactory.getUserData().build();
        userId = (String) userData.get("userId");

        Response response = ApiUtils.postRequest("/api/users", userData);

        assertEquals(response.getStatusCode(), 200, "Create user failed");
        assertEquals(response.jsonPath().getString("name"), "John Doe", "User Name is incorrect");
        assertEquals(response.jsonPath().getString("email"), "john@example.com", "User Email is incorrect");
        assertEquals(response.jsonPath().getString("accountType"), "premium", "User Account Type is incorrect");

    }

    @Test
    public void testGetUser(){
        attachLog("API test to verify get user");
        //create user
        Map<String, Object> userData = TestDataFactory.getUserData().build();
        userId = ApiUtils.createUser(userData);

        Response response = ApiUtils.getRequest("/api/users/" + userId);
        assertEquals(response.getStatusCode(), 200, "Get user failed");
        assertNotNull(response.jsonPath().getString("name"), "User name is incorrect");
    }

    @Test
    public void testUpdateUser(){
        attachLog("API test to verify update user");
        //create user
        Map<String, Object> userData = TestDataFactory.getUserData().build();
        userId = ApiUtils.createUser(userData);

        Map<String, Object> updatedUserData = TestDataFactory.getUserData()
                .name("John Smith")
                .build();
        Response response = ApiUtils.putRequest("/api/users/" + userId, updatedUserData);
        assertEquals(response.getStatusCode(), 200, "Update user failed");
        assertEquals(response.jsonPath().getString("name"), "John Smith", "User name not updated");
    }

    @Test
    public void testDeleteUser(){
        attachLog("API test to verify delete user");
        //create user
        Map<String, Object> userData = TestDataFactory.getUserData().build();
        userId = ApiUtils.createUser(userData);

        Response response = ApiUtils.deleteRequest("/api/users/" + userId);
        assertEquals(response.getStatusCode(), 200, "Delete user failed");
    }

    @Test
    public void testInvalidUserCreation(){
        attachLog("API test to verify create user with invalid data");
        Map<String, Object> invalidUserData = TestDataFactory.getUserData()
                .name("")
                .build();
        Response response = ApiUtils.postRequest("/api/users", invalidUserData);
        assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void testInvalidAuthentication() {
        attachLog("API test to verify user API with invalid auth");
        Response response = given()
                .header("X-API_KEY", "invalid_key")
                .contentType("application/json")
                .body(TestDataFactory.getUserData().build())
                .post(ConfigLoader.getBaseUrl() + "/api/users");
        assertEquals(response.getStatusCode(), 401);
        assertEquals(response.jsonPath().getString("message"), "Invalid token");
    }

    @Test
    public void testUnauthorizedAccess() {
        attachLog("API test to verify user API without authorization");
        Response response = given()
                .header("X-API_KEY", "valid_key_without_access_to_resource")
                .contentType("application/json")
                .body(TestDataFactory.getUserData().build())
                .post(ConfigLoader.getBaseUrl() + "/api/users");
        assertEquals(response.getStatusCode(), 403);
        assertEquals(response.jsonPath().getString("message"), "You do not have permissions");
    }

}