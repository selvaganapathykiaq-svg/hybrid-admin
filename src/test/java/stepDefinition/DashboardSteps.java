package stepDefinition;

import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Pages.DashboardPages;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.EmailUtils;
import utilities.EmailUtils.MailboxState;

public class DashboardSteps {
	private MailboxState mailboxstate;
	WebDriver driver= driverFactory.getDriver();
	DashboardPages page=new DashboardPages(driver);
	
	
	
	/*
	@When("user enter username ,password,valid otp and  click login")
	public void user_enter_username_password_valid_otp_and_click_login() throws Exception {
	    // Write code here that turns the phrase above into concrete actions
		page.ClickLogo();
		 page.validUn();
		 page.validPw();
		 mailboxstate=EmailUtils.captureMailboxState();
		 page.ClickLogin();
			String otp =EmailUtils.getOTP(mailboxstate,"support.kiaq@gmail.com" , "Welcome, OTP received", 60);
		
			page.Enterotp(otp);
			page.clickAuthrizeAdmin();
	   // throw new io.cucumber.java.PendingException();
	}
	@Then("dashborad should displayed")
	public void dashborad_should_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		
	  //  throw new io.cucumber.java.PendingException();
	}
*/
	
	
	
	@Given("admin is already logged in and dashboard page is displayed")
	public void admin_is_already_logged_in_and_dashboard_page_is_displayed() throws Exception {
	    // Write code here that turns the phrase above into concrete actions
	/*	page.ClickLogo();
		 page.validUn();
		 page.validPw();
		 mailboxstate=EmailUtils.captureMailboxState();
		 page.ClickLogin();
			String otp =EmailUtils.getOTP(mailboxstate,"support.kiaq@gmail.com" , "Welcome, OTP received", 60);
		
			page.Enterotp(otp);
	
			
		//	mailboxstate=EmailUtils.captureMailboxState();
			page.clickAuthrizeAdmin();      */
	   // throw new io.cucumber.java.PendingException();    */
	}
	
	
	
/*	Given("admin is already logged in and dashboard page is displayed")
	public void admin_is_already_logged_in_and_dashboard_page_is_displayed() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}  */
	@Then("Admin Command Center heading should be displayed")
	public void admin_command_center_heading_should_be_displayed() throws Exception {
	    // Write code here that turns the phrase above into concrete actions
		page.ClickLogo();
		 page.validUn();
		 page.validPw();
		 mailboxstate=EmailUtils.captureMailboxState();
		 page.ClickLogin();
			String otp =EmailUtils.getOTP(mailboxstate,"support.kiaq@gmail.com" , "Welcome, OTP received", 60);
			page.Enterotp(otp);
			page.clickAuthrizeAdmin();     
			
			
		page.verifydashboardheading();
	   // throw new io.cucumber.java.PendingException();
	}
	@Then("dashboard description should be displayed")
	public void dashboard_description_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifydashboarddescription();
	 //   throw new io.cucumber.java.PendingException();
	}

	
	@Then("Pending Coupons count should be displayed")
	public void pending_coupons_count_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifypendingcoupon();
	  //  throw new io.cucumber.java.PendingException();
	}

	
	@Then("Gross Platform Tuition card should be displayed")
	public void gross_platform_tuition_card_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifyplatformtution();
	  //  throw new io.cucumber.java.PendingException();
	}
	@Then("Gross Platform Tuition amount should be displayed")
	public void gross_platform_tuition_amount_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifygrossvalue();
	  //  throw new io.cucumber.java.PendingException();
	}
	@Then("Gross Platform Tuition currency should be displayed")
	public void gross_platform_tuition_currency_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifygrossvalue();
	  //  throw new io.cucumber.java.PendingException();
	}

	
	@Then("Accredited Institutes card should be displayed")
	public void accredited_institutes_card_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.accrecitedinstitute();
	  //  throw new io.cucumber.java.PendingException();
	}
	@Then("Accredited Institutes count should be displayed")
	public void accredited_institutes_count_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifyaccrecitedinstitutecount();
	   // throw new io.cucumber.java.PendingException();
	}
	@Then("Accredited Institutes description should be displayed")
	public void accredited_institutes_description_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifyinstitutedescription();
	  //  throw new io.cucumber.java.PendingException();
	}


	@Then("Pending Courses count should be displayed")
	public void pending_courses_count_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifypendingcoursecount();
	 //   throw new io.cucumber.java.PendingException();
	}

	
	@When("user click the notification icon")
	public void user_click_the_notification_icon() {
	    // Write code here that turns the phrase above into concrete actions
		page.clicknotification();
		
	   // throw new io.cucumber.java.PendingException();
	}
	@Then("notification panel should be displayed")
	public void notification_panel_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifynotification();
		page.clicknotification();
	   // throw new io.cucumber.java.PendingException();
	}


	@Then("Moderation and Compliance Action Queues heading should be displayed")
	public void moderation_and_compliance_action_queues_heading_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifymoderationheader();
	   // throw new io.cucumber.java.PendingException();
	}


	@Then("Institute Approvals count should be displayed")
	public void institute_approvals_count_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifyinstituteapprovalcount();
	   // throw new io.cucumber.java.PendingException();
	}


	@Then("Registered Learners card should be displayed")
	public void registered_learners_card_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifyregisterlearncard();
	   // throw new io.cucumber.java.PendingException();
	}
	@Then("Registered Learners count should be displayed")
	public void registered_learners_count_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifyregisterlearncardcount();
	   // throw new io.cucumber.java.PendingException();
	}
	@Then("Registered Learners description should be displayed")
	public void registered_learners_description_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifyregisterlearncarddescription();
	   // throw new io.cucumber.java.PendingException();
	}

	
	@When("user click the profile icon")
	public void user_click_the_profile_icon() {
	    // Write code here that turns the phrase above into concrete actions
		page.clickprofile();
	 //   throw new io.cucumber.java.PendingException();
	}
	@Then("profile menu should be displayed")
	public void profile_menu_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifyadminprofile();
	   // throw new io.cucumber.java.PendingException();
	}

	
	@When("user click the sidebar arrow icon")
	public void user_click_the_sidebar_arrow_icon() {
	    // Write code here that turns the phrase above into concrete actions
		page.clicksidebar();
	  //  throw new io.cucumber.java.PendingException();
	}
	@Then("sidebar should be expanded or collapsed")
	public void sidebar_should_be_expanded_or_collapsed() {
	    // Write code here that turns the phrase above into concrete actions
		page.verifysidebar();
		page.clicksidebar();
	    throw new io.cucumber.java.PendingException();
	}

	
	@Then("Pending Refunds count should be displayed")
	public void pending_refunds_count_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
	}

	
	@Then("Published Courses card should be displayed")
	public void published_courses_card_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
	}
	@Then("Published Courses count should be displayed")
	public void published_courses_count_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
	}

}
