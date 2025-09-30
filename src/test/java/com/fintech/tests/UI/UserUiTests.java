package com.fintech.tests.UI;


import com.fintech.pages.UserRegistrationPage;
import com.fintech.utils.TestDataFactory;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.annotations.Test;

import java.util.Map;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class UserUiTests extends BaseUiTest {

    @Test
    @Step("Testing user registration flow")
    @Description("Verifies the user registration flow with valid input")
    public void testUserRegistrationFlow(){
        UserRegistrationPage userRegistrationPage = new UserRegistrationPage(driver);

        userRegistrationPage.navigateToUserRegistrationPage();
        String pageTitle = userRegistrationPage.getPageTitle();
        assertTrue(pageTitle.contains("user-registration"), "User Registration Page not loaded");

        Map<String, Object> userData = TestDataFactory.getUserData().build();
        userRegistrationPage.enterName((String) userData.get("name"));
        userRegistrationPage.enterEmail((String) userData.get("email"));
        userRegistrationPage.enterAccountType((String) userData.get("accountType"));

        userRegistrationPage.submitForm();
        assertTrue(driver.getTitle().contains("User Registration"));
        attachLog("User registration successful for user with name: " + userData.get("name"));
    }

    @Test
    @Step("Testing user registration error")
    @Description("Verifies error handling with invalid input")
    public void testUserRegistrationError(){

        UserRegistrationPage userRegistrationPage = new UserRegistrationPage(driver);

        userRegistrationPage.navigateToUserRegistrationPage();
        String pageTitle = userRegistrationPage.getPageTitle();
        assertTrue(pageTitle.contains("user-registration"), "User Registration Page not loaded");

        userRegistrationPage.enterName("");
        userRegistrationPage.enterEmail("");
        userRegistrationPage.enterAccountType("premium");

        userRegistrationPage.submitForm();

        assertEquals(userRegistrationPage.getErrorMessage(), "Error: Invalid input");
        attachLog("User registration error successful for user without valid name");
    }
}