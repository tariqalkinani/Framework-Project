package Pages;

import Utils.CommonMethods;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage extends CommonMethods {

    @FindBy(xpath = "(//a[@class='oxd-main-menu-item'])[2]")
    public WebElement pimOption;

    @FindBy(xpath = "//a[text()='Employee List']")
    public WebElement empListOption;

    @FindBy(xpath = "(//a[text()='Add Employee'])[1]")
    public WebElement addEmpOption;

    @FindBy(xpath="//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']")
    public WebElement dashboardMessage;

    public DashboardPage(){
        PageFactory.initElements(driver,this);
    }

}
