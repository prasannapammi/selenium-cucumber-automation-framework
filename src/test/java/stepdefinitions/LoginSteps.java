package stepdefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;
import org.testng.Assert;
import org.openqa.selenium.By;
import utils.DriverFactory;

public class LoginSteps {

    LoginPage loginPage;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        DriverFactory.getDriver().get("https://www.saucedemo.com/");
        loginPage = new LoginPage(DriverFactory.getDriver());
    }

    @When("user enters username and password")
    public void user_enters_credentials() {
        loginPage.login("standard_user", "secret_sauce");
    }

    @Then("user should see homepage")
    public void user_should_see_homepage() {
        String currentUrl = DriverFactory.getDriver().getCurrentUrl();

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
    @When("user clicks login without entering credentials")
    public void user_clicks_login_without_entering_credentials() {
        loginPage.clickLogin();
    }
    @Then("user should see error message for empty fields")
    public void user_should_see_error_for_empty_fields() {
        String error = loginPage.getErrorMessage();

        Assert.assertTrue(error.contains("Username is required"),
                "Expected error message not displayed");
    }
    @When("user enters locked username and password")
    public void user_enters_locked_user_credentials() {
        loginPage.login("locked_out_user", "secret_sauce");
    }
    @Then("user should see locked user error message")
    public void user_should_see_locked_user_error() {
        String error = loginPage.getErrorMessage();

        Assert.assertTrue(error.contains("locked out"),
                "Locked user error not displayed");
    }
}