package stepdefinations;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class UserRegistration {

    WebDriver driver;

    @Given("I am on user registration page")
    public void i_am_on_user_registration_page() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://stock.scriptinglogic.in/4fields.html");
      }

    @When("I enter below Data")
    public void i_enter_below_data(DataTable dataTable) {

        List<List<String>> list = dataTable.asLists();

        driver.findElement(By.id("name")).sendKeys(list.get(0).get(0));
        driver.findElement(By.id("email")).sendKeys(list.get(0).get(1));
        driver.findElement(By.id("contact")).sendKeys(list.get(0).get(2));
        driver.findElement(By.id("city")).sendKeys(list.get(0).get(3));

    }
    @When("I click on submit button")
    public void i_click_on_submit_button() throws InterruptedException {
        Thread.sleep(2000);
       driver.findElement(By.xpath("//button")).click();
    }

    @Then("user should be added")
    public void user_should_be_added() {

    }


   /* @Given("I am on user registration page - {int}-fields form")
    public void iAmOnUserRegistrationPageFieldsForm(int arg0) {
    }*/

    @Given("I am on user registration page - multiple fields form")
    public void iAmOnUserRegistrationPageMultipleFieldsForm() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://stock.scriptinglogic.in/multipleElements.html");

    }

    @When("I enter below Data on multiple fields form")
    public void iEnterBelowDataOnMultipleFieldsForm(DataTable dataTable) {

        List<List<String>> list = dataTable.asLists();

        driver.findElement(By.id("input1")).sendKeys(list.get(0).get(0));
        driver.findElement(By.id("input2")).sendKeys(list.get(0).get(1));
        driver.findElement(By.id("input3")).sendKeys(list.get(0).get(2));
        driver.findElement(By.id("input4")).sendKeys(list.get(0).get(3));
        driver.findElement(By.id("input5")).sendKeys(list.get(0).get(4));
        driver.findElement(By.id("input6")).sendKeys(list.get(0).get(5));
        driver.findElement(By.id("input7")).sendKeys(list.get(0).get(6));
        driver.findElement(By.id("input8")).sendKeys(list.get(0).get(7));
        driver.findElement(By.id("input9")).sendKeys(list.get(0).get(8));
        driver.findElement(By.id("input10")).sendKeys(list.get(0).get(9));

    }

    @When("I enter {} , {} , {} , {}")
    public void iEnterNameEmailPhoneCity(String name,String email,String contact,String city) {

        driver.findElement(By.id("name")).sendKeys(name);
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("contact")).sendKeys(contact);
        driver.findElement(By.id("city")).sendKeys(city);

    }
}
