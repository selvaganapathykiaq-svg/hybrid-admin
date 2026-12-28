package stepDefinition;

import org.openqa.selenium.WebDriver;
import utilities.EmailUtils;
import utilities.EmailUtils.MailboxState;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	private MailboxState mailboxstate;
	WebDriver driver= driverFactory.getDriver();
Loginpage page=new Loginpage(driver);

	@Given("User is on login page")
	public void user_is_on_login_page() {
		page.ClickLogo();
	//    Assert.assertTrue(page.isLoginpageDisplayed(), "Loginpage is not displayed ");
	}
	@Given("User enters the {string} of user")
	public void user_enters_the_of_user(String string) {
	//page.ClickLogo();
	   page.EnterUsername(string);
	}
	@Given("User enters the {string} of password")
	public void user_enters_the_of_password(String string) {
	   page.EnterPassword(string);
	}
	@When("User clicks the sign-in button")
	public void user_clicks_the_sign_in_button() {
	  page.ClickLogin();
	}
	@Then("User will navigate to the dashboard with {string}")
	public void user_will_navigate_to_the_dashboard_with(String string) {
	   Assert.assertTrue(page.IsErrorDisplayed(), "User is not navigated to dashboard");
	}
	
	
	@When("user enter valid login details")
	public void user_enter_valid_login_details() {
	    // Write code here that turns the phrase above into concrete actions
	//	page.ClickLogo();
	//	 page.validUn();;
	//	 page.validPw();;
	//	 page.ClickLogin();
	   // throw new io.cucumber.java.PendingException();
	}
	@Then("otp page should displayed")
	public void otp_page_should_displayed() {
	    // Write code here that turns the phrase above into concrete actions
	//	 page.IsOtpPageDisplayed();
	   // throw new io.cucumber.java.PendingException();
	}

	
	@When("user enter valid otp and  click login")
	public void user_enter_valid_otp_and_click_login() throws Exception {
	    // Write code here that turns the phrase above into concrete actions
	//	mailboxstate=EmailUtils.captureMailboxState();
		page.ClickLogo();
		 page.validUn();
		 page.validPw();
		 mailboxstate=EmailUtils.captureMailboxState();
		 page.ClickLogin();
			String otp =EmailUtils.getOTP(mailboxstate,"support.kiaq@gmail.com" , "Welcome, OTP received", 60);
		//	Thread.sleep(15000);
			page.Enterotp(otp);
		//	Thread.sleep(15000);
			
		//	mailboxstate=EmailUtils.captureMailboxState();
			page.clickAuthrizeAdmin();
		//	Thread.sleep(10000);
			
	  //  throw new io.cucumber.java.PendingException();
	}
	@Then("dashborad should be displayed")
	public void dashborad_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		
	  //  throw new io.cucumber.java.PendingException();
	}
	
	
	
/*	@When("user enter valid otp")
	public void user_enter_valid_otp() throws Exception {
	    // Write code here that turns the phrase above into concrete actions
		//mailboxstate =EmailUtils.captureMailboxState();
		String otp =EmailUtils.getOTP(mailboxstate, null, null, 60);
		page.Enterotp(otp);
	 //   throw new io.cucumber.java.PendingException();
	}
	@When("User clicks login button")
	public void user_clicks_login_button() throws Exception {
	    // Write code here that turns the phrase above into concrete actions

		mailboxstate=EmailUtils.captureMailboxState();
		page.ClickLogin();
	  //  throw new io.cucumber.java.PendingException();
	}
	@Then("admin dashborad should  be display")
	public void admin_dashborad_should_be_display() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		Thread.sleep(5000);
	  //  throw new io.cucumber.java.PendingException();
	}     */

}
