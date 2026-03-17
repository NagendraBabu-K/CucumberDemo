package stepsDefinitions;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;

public class Steps
{
WebDriver driver;
	
	@Given("the user is on the nopCommerce login page")
	public void navigateToLoginPage() throws InterruptedException {
	  
		driver=new ChromeDriver();
		driver.get("http://localhost/opencart/upload/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[@title='My Account']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[normalize-space()='Login']")).click();
		Thread.sleep(2000);
	}
	
	@When("the user enters valid credentials \\(username: {string}, password: {string})")
	public void the_user_enters_valid_credentials_username_password(String user, String pwd) {
	
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(user);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(pwd);
		
	}


	@When("the user clicks on the Login button")
	public void the_user_clicks_on_the_login_button() {
	   
		driver.findElement(By.xpath("//input[@value='Login']")).click();
	}

	@Then("the user should be redirected to the My Account page")
	public void the_user_should_be_redirected_to_the_my_account_page() {
	   boolean status=driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
	   Assert.assertEquals(status,true);
	}
	
	@Then("the user clicks on the Logout link")
	public void the_user_clicks_on_the_logout_link() throws InterruptedException {
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
	    driver.quit();
	}

	


}
