package weeklyassessment;



import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Assert;

import java.time.Duration;

public class loginsteps {

    WebDriver driver;

    @Given("browser is open")
    public void browser_is_open() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @And("user is on google search page")
    public void user_is_on_google_search_page() {
        driver.get("https://www.google.com");
    }

    @When("user enters a text in search box")
    public void user_enters_a_text_in_search_box() {
        driver.findElement(By.name("q")).sendKeys("Selenium BDD");
        driver.findElement(By.name("q")).submit();
    }

    @Then("user is navigated to search results")
    public void user_is_navigated_to_search_results() {
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Selenium BDD"));
        driver.quit();
    }
}

