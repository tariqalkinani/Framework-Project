package Pages;

import Utils.CommonMethods;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends CommonMethods {

    @FindBy(xpath="//input[@name='username']")
    public WebElement usernameField;

    @FindBy(xpath="//input[@name='password']")
    public WebElement passwordField;

    @FindBy(xpath="//button[@type='submit']")
    public WebElement loginButton;

    @FindBy(xpath="//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")
    public WebElement userNameEmpty;

    @FindBy(xpath="//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")
    public WebElement passwordEmpty;

    @FindBy(xpath = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
    public WebElement invalidCredMessage;

    public LoginPage(){
        PageFactory.initElements(driver,this);
    }
}
