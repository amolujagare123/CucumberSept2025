package stepdefinations;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginSD {
    WebDriver driver;

    @Given("I am on login page")
    public void loginPage()
    {
        System.out.println("I am on login page");

        driver.get("https://stock.scriptinglogic.in/");

    }


    @When("I enter correct username and password")
    public void i_enter_correct_username_and_password() {

        System.out.println("I enter correct username and password");

        driver.findElement(By.id("login-username")).sendKeys("admin");
        driver.findElement(By.id("login-password")).sendKeys("admin");
    }
    @When("I click on login button")
    public void i_click_on_login_button() {
        System.out.println("I click on login button");
        driver.findElement(By.name("submit")).click();
    }
    @Then("I go to homepage")
    public void i_go_to_homepage() {
        System.out.println("I go to homepage");

        String expected = "POSNIC - Dashboard";
        String actual = driver.getTitle();

        Assert.assertEquals("",expected,actual);

    }

    @When("I enter incorrect username and password")
    public void iEnterInCorrectUsernameAndPassword() {
        driver.findElement(By.id("login-username")).sendKeys("dsdsd");
        driver.findElement(By.id("login-password")).sendKeys("dsdsds");

    }

    @When("I enter blank username and password")
    public void iEnterAdminAsUsernameAndAdminAsPassword() {
        driver.findElement(By.id("login-username")).sendKeys("");
        driver.findElement(By.id("login-password")).sendKeys("");

    }

    @Then("I should get error")
    public void iShouldGetError() {
    }

    @When("I enter username as {string} and password as {string}")
    public void iEnterUsernameAsAndPasswordAs(String username, String password) {

        driver.findElement(By.id("login-username")).sendKeys(username);
        driver.findElement(By.id("login-password")).sendKeys(password);
    }

    @Given("I open browser")
    public void iOpenBrowser() {
        driver = new ChromeDriver();

    }

    @And("I maximize it")
    public void iMaximizeIt() {
        driver.manage().window().maximize();
    }
}
