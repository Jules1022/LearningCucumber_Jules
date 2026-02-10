package StepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginSteps {

    WebDriver driver;

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        driver = new ChromeDriver();
        driver.get("https://www.ndosiautomation.co.za/#practice");
        driver.manage().window().maximize();

    }

    @When("the user enters valid email {}")
    public void the_user_enters_valid_email(String email) {
        driver.findElement(By.xpath("//*[@id=\"login-email\"]")).sendKeys(email);

    }

    @And("the user enters valid password {}")
    public void the_user_enters_valid_password(String password) {
        driver.findElement(By.xpath("//*[@id=\"login-password\"]")).sendKeys(password);
    }

    @And("the user clicks the login button")
    public void the_user_clicks_the_login_button() {
        driver.findElement(By.xpath("//*[@id=\"login-submit\"]")).click();
    }


    @Then("the user is successfully logged in")
    public void theUserIsSuccessfullyLoggedIn() {
        driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2")).isDisplayed();
    }
}
