package Pages;

import Utils.CommonMethods;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddEmployeePage extends CommonMethods {

    @FindBy(xpath = "//input[@name='firstName']")
    public WebElement firstnamelocator;

    @FindBy(xpath = "//input[@name='middleName']")
    public WebElement middlenameloctor;

    @FindBy(xpath = "//input[@name='lastName']")
    public WebElement lastnamelocator;

    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
    public WebElement saveButton;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    public WebElement employeeIdButton;

    @FindBy(xpath="(//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message'])[1]")
    public WebElement firstNameEmpty;

    @FindBy(xpath="(//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message'])[2]")
    public WebElement lastNameEmpty;

    public AddEmployeePage(){
        PageFactory.initElements(driver,this);
    }
}
