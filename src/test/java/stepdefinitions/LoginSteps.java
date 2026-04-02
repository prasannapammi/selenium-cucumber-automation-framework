package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import pages.LoginPage;
import org.testng.Assert;
import org.openqa.selenium.By;

public class LoginSteps extends BaseTest {

    LoginPage loginPage;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
    }

    @When("user enters username and password")
    public void user_enters_credentials() {
        loginPage.login("standard_user", "secret_sauce");
    }

    @Then("user should see homepage")
    public void user_should_see_homepage() {
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory"),
                "Login failed - user is not on homepage");
    }
    @When("user enters invalid username and password")
    public void user_enters_invalid_credentials() {
        loginPage.login("wrong_user", "wrong_pass");
    }

    @Then("user should see error message")
    public void user_should_see_error_message() {

        String errorMessage = loginPage.getErrorMessage();

        Assert.assertTrue(errorMessage.contains("Username and password do not match"),
                "Error message not displayed");
    }
}