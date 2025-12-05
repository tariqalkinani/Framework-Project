package Steps;

import Utils.CommonMethods;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginSteps extends CommonMethods {

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
        sendText(Utils.ConfigReader.read("username"), loginPage.usernameField);
        sendText(Utils.ConfigReader.read("password"), loginPage.passwordField);
    }
    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        click(loginPage.loginButton);
    }
    @Then("user is able to login successfully")
    public void user_is_able_to_login_successfully() {
        Assert.assertTrue(dashboardPage.dashboardMessage.isDisplayed());
        System.out.println("You've logged in successfully!");
    }
    @When("user does not enter a username")
    public void user_does_not_enter_a_username() {
        //sendText(Utils.ConfigReader.read(""), loginPage.usernameField);
        sendText(Utils.ConfigReader.read("password"), loginPage.passwordField);
    }

    @Then("user is able to see a username error")
    public void user_is_able_to_see_a_username_error() {
        String expectedUsernameameEmpty=loginPage.userNameEmpty.getText();
        Assert.assertEquals("Username cannot be empty.",expectedUsernameameEmpty);
        System.out.println("Error message displayed");
    }


    @When("user does not enter a password")
    public void user_does_not_enter_a_password() {
        sendText(Utils.ConfigReader.read("username"), loginPage.usernameField);
        //sendText(Utils.ConfigReader.read(""), loginPage.passwordField);
    }

    @Then("user is able to see a password error")
    public void user_is_able_to_see_a_password_error() {
        String expectedPasswordEmpty=loginPage.passwordEmpty.getText();
        Assert.assertEquals("Password is empty.",expectedPasswordEmpty);
        System.out.println("Error Message Displayed");
    }

    @When("user enters invalid username and password")
    public void user_enters_invalid_username_and_password() {
        //sendText(Utils.ConfigReader.read("baba"), loginPage.usernameField);
        //sendText(Utils.ConfigReader.read("Jones123"), loginPage.passwordField);
        WebElement userName= driver.findElement(By.xpath("//input[@name='username']"));
        WebElement passWord= driver.findElement(By.xpath("//input[@name='password']"));
        userName.sendKeys("baba");
        passWord.sendKeys("Jones123");
    }

    @Then("user is able to see error message")
    public void user_is_able_to_see_error_message() {
        String expectedInvalidCredMessage=loginPage.invalidCredMessage.getText();
        Assert.assertEquals("Invalid credentials",expectedInvalidCredMessage);
        System.out.println("Error Message Displayed!");
    }

}
