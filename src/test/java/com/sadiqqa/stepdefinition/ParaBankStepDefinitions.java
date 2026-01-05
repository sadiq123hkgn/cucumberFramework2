package com.sadiqqa.stepdefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ParaBankStepDefinitions {

	WebDriver driver;

	// ⚠️ IMPORTANT:
	// ParaBank demo users become invalid after few logins
	// Always create a NEW user from Register page if login fails
	String username = "john";        // try default demo user
	String password = "demo";        // try default demo password

	@Given("launch the application")
	public void launch_the_application() {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");

		System.out.println("Application launched");
	}

	@When("enter the username and password")
	public void enter_the_username_and_password() {

		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);

		System.out.println("Username and password entered");
	}

	@When("click on login button")
	public void click_on_login_button() {

		driver.findElement(By.xpath("//input[@value='Log In']")).click();
		System.out.println("Login button clicked");
	}

	@Then("display account overview page")
	public void display_account_overview_page() {

		boolean isDisplayed = driver.getPageSource().contains("Accounts Overview");

		if (isDisplayed) {
			System.out.println("Account Overview page displayed");
		} else {
			throw new AssertionError("Login failed – Account Overview page not found");
		}
	}

	@Then("logout the application")
	public void logout_the_application() {

		driver.findElement(By.linkText("Log Out")).click();
		System.out.println("Logged out successfully");
	}

	@Then("close the application")
	public void close_the_application() {

		driver.quit();
		System.out.println("Application closed");
	}
	@When("click on open account option")
	public void click_on_open_account_option() {
		// Write code here that turns the phrase above into concrete actions
		driver.findElement(By.linkText("Open New Account")).click();
		System.out.println("Open New Account option clicked");
	}

	@Then("click on open new account button")
	public void click_on_open_new_account_button() {
		// Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//input[@value='Open New Account']")).click();
		System.out.println("Open New Account button clicked");
	}

	@Then("new account is created")
	public void new_account_is_created() {
		// Write code here that turns the phrase above into concrete actions
		String accountDetails = driver.findElement(By.xpath("//p[2]")).getText();
		System.out.println("New account created: " + accountDetails);
	}
	@When("enter the username as {string} and password as {string}")
	public void enter_the_username_as_and_password_as(String username, String password) {
		// Write code here that turns the phrase above into concrete actions
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
	}

	@Then("validate error message")
	public void validate_error_message() {
		// Write code here that turns the phrase above into concrete actions
		String errorMessage = driver.findElement(By.xpath("//p[@class='error']")).getText();
		System.out.println("Error message displayed: " + errorMessage);
	}
	@Given("user is navigating to signup page")
	public void user_is_navigating_to_signup_page() {
		// Write code here that turns the phrase above into concrete actions
		driver.navigate().to("https://parabank.parasoft.com/parabank/register.htm");
	}

	@When("user entered signup details")
	public void user_entered_signup_details(io.cucumber.datatable.DataTable dataTable) {
		// Write code here that turns the phrase above into concrete actions
		// For automatic transformation, change DataTable to one of
		// E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
		// Map<K, List<V>>. E,K,V must be a String, Integer, Float,
		// Double, Byte, Short, Long, BigInteger or BigDecimal.
		//
		// For other transformations you can register a DataTableType.	
		List<List<String>> signupDetails = dataTable.asLists();
		driver.findElement(By.id("customer.firstName")).sendKeys(signupDetails.get(0).get(0));
		driver.findElement(By.id("customer.lastName")).sendKeys(signupDetails.get(0).get(1));
		driver.findElement(By.id("customer.address.street")).sendKeys(signupDetails.get(0).get(2));
		driver.findElement(By.id("customer.address.city")).sendKeys(signupDetails.get(0).get(3));
		driver.findElement(By.id("customer.address.state")).sendKeys(signupDetails.get(0).get(4));
		driver.findElement(By.id("customer.address.zipCode")).sendKeys(signupDetails.get(0).get(5));
		driver.findElement(By.id("customer.phoneNumber")).sendKeys(signupDetails.get(0).get(6));
		driver.findElement(By.id("customer.ssn")).sendKeys(signupDetails.get(0).get(7));
		driver.findElement(By.id("customer.username")).sendKeys(signupDetails.get(0).get(8));
		driver.findElement(By.id("customer.password")).sendKeys(signupDetails.get(0).get(9));
		driver.findElement(By.id("repeatedPassword")).sendKeys(signupDetails.get(0).get(10));

	}

	@Then("click on register button")
	public void click_on_register_button() {
		// Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//input[@value='Register']")).click();
		System.out.println("Register button clicked");	
	}

	@Then("validate succesful registration message")
	public void validate_succesful_registration_message() {
		// Write code here that turns the phrase above into concrete actions
		String registrationMessage = driver.findElement(By.xpath("//p[contains(text(),'Your account was created successfully. You are now')]")).getText();
		System.out.println("Registration message displayed: " + registrationMessage);
	}

	@When("enter first name as {string} and last name as {string}")
	public void enter_first_name_as_and_last_name_as(String firstname, String lastname) {
		// Write code here that turns the phrase above into concrete actions
		driver.findElement(By.id("customer.firstName")).sendKeys(firstname);
		driver.findElement(By.id("customer.lastName")).sendKeys(lastname);
	}

	@When("enter address as {string}, city as {string}, state as {string} and zip code as {string}")
	public void enter_address_as_city_as_state_as_and_zip_code_as(String address, String city, String state, String zipCode) {
		// Write code here that turns the phrase above into concrete actions
		driver.findElement(By.id("customer.address.street")).sendKeys(address);
		driver.findElement(By.id("customer.address.city")).sendKeys(city);
		driver.findElement(By.id("customer.address.state")).sendKeys(state);
		driver.findElement(By.id("customer.address.zipCode")).sendKeys(zipCode);
	}

	@When("enter phone number as {string}")
	public void enter_phone_number_as(String phoneNumber) {
		// Write code here that turns the phrase above into concrete actions
		driver.findElement(By.id("customer.phoneNumber")).sendKeys(phoneNumber);
	}

	@When("enter SSN as {string}")
	public void enter_ssn_as(String ssn) {
		// Write code here that turns the phrase above into concrete actions
		driver.findElement(By.id("customer.ssn")).sendKeys(ssn);
	}

	@When("enter username as {string},Password as {string} and confirm password as {string}")
	public void enter_username_as_password_as_and_confirm_password_as(String username, String password, String repeatedPassword) {
		// Write code here that turns the phrase above into concrete actions
		driver.findElement(By.id("customer.username")).sendKeys(username);
		driver.findElement(By.id("customer.password")).sendKeys(password);
		driver.findElement(By.id("repeatedPassword")).sendKeys(repeatedPassword);
	}

	@When("clik on register button")
	public void clik_on_register_button() {
		// Write code here that turns the phrase above into concrete actions
driver.findElement(By.xpath("//input[@value='Register']")).click();
		System.out.println("Register button clicked");
	}
}
