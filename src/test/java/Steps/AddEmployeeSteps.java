package Steps;

import Utils.CommonMethods;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.plugin.event.Node;
import org.junit.Assert;

public class AddEmployeeSteps extends CommonMethods {

    @When("user clicks on PIM option")
    public void user_clicks_on_pim_option() {
       click(dashboardPage.pimOption);
    }

    @When("user clicks on Add Employee button")
    public void user_clicks_on_add_employee_button() {
       click(dashboardPage.addEmpOption);
    }

    @When("user enters firstname and middlename and lastname")
    public void user_enters_firstname_and_middlename_and_lastname() {
        sendText("Tariq", addEmployeePage.firstnamelocator);
        sendText("A", addEmployeePage.middlenameloctor);
        sendText("AlKinani", addEmployeePage.lastnamelocator);
    }

    @When("user clicks on save button")
    public void user_clicks_on_save_button() {
        click(addEmployeePage.saveButton);
    }

    @Then("employee is added successfully")
    public void employee_is_added_successfully() {
        System.out.println("Employee has been added successfully!!!");
    }

    @When("user enters firstname and middlename and lastname and employee ID")
    public void user_enters_firstname_and_middlename_and_lastname_and_employee_id() {
        sendText("Bariq", addEmployeePage.firstnamelocator);
        sendText("B", addEmployeePage.middlenameloctor);
        sendText("AlBinani", addEmployeePage.lastnamelocator);
        sendText("101010", addEmployeePage.employeeIdButton);
    }

    @When("user enters invalid employee information")
    public void user_enters_invalid_employee_information() {
        sendText("", addEmployeePage.firstnamelocator);
        sendText("", addEmployeePage.lastnamelocator);
    }

    @Then("user is able to see error")
    public void user_is_able_to_see_error() {
        String expectedFirstNameEmpty=addEmployeePage.firstNameEmpty.getText();
        String expectedLastNameEmpty=addEmployeePage.lastNameEmpty.getText();
        Assert.assertEquals("Required",expectedFirstNameEmpty);
        Assert.assertEquals("Required",expectedLastNameEmpty);
        System.out.println("Required Field Displayed");
    }

}
