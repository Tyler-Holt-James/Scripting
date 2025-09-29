package steps;

import dto.Input;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.*;
import org.junit.Assert;
import po.*;
import utils.DriverManager;

import java.util.Map;

public class Steps
{

    DriverManager driverManager;
    HomePage homePage;

    @DataTableType
    public Input decode(Map<String, String> row)
    {
        return Input.decode(row);
    }

    @Given("I open a browser")
    public void iOpenABrowser()
    {
        driverManager = new DriverManager();
        homePage = new HomePage();
    }

    @When("I navigate to the home page")
    public void iNavigateToTheHomePage()
    {
        homePage.go();
    }

    @And("I enter the following form data:")
    public void iEnterTheFollowingFormData(Input input)
    {
        homePage.populate(input);
    }

    @Then("I confirm the form is complete")
    public void iConfirmTheFormIsComplete()
    {
        Assert.assertTrue(homePage.confirm());
    }
}