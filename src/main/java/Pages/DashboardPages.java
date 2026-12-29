package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class DashboardPages {
	private Elementutils utils;
	 public DashboardPages( WebDriver driver) {
		this.utils= new Elementutils(driver);
}
	 private By dashbaordheading = By.xpath("//h1[contains(text(),'Admin')]");
	 public boolean verifydashboardheading() {
		 return utils.isDisplayed(dashbaordheading);
	 }
	 
	 private By dashbaorddescription = By.xpath("//p[contains(text(),'Platform ')]");
	 public boolean verifydashboarddescription() {
		 return utils.isDisplayed(dashbaorddescription);
	 }
	 
	 private By pendingcoupon = By.xpath("//p[contains(text(),'PENDING COUPONS')]");
	 public boolean verifypendingcoupon() {
		 return utils.isDisplayed(pendingcoupon);
	 }
	 
	 private By platformtution = By.xpath("//p[contains(text(),'GROSS PLATFORM')]");
	 public boolean verifyplatformtution() {
		 return utils.isDisplayed(platformtution);
	 }
	 
	 private By grossplatformvalue =By.xpath("//h2[@data-testid=\"dashboard-stat-value-gross-platform-tuition\"]");
	 public boolean verifygrossvalue() {
		 return utils.isDisplayed(grossplatformvalue);
	 }
	 
	 private By accrecitedinstitute = By.xpath("//p[contains(text(),'ACCREDITED')]");
	 public boolean accrecitedinstitute() {
		 return utils.isDisplayed(accrecitedinstitute);
	 }
	 
	 private By accrecitedinstitutecount =By.xpath("//h2[@data-testid=\"dashboard-stat-value-accredited-institutes\"]");
	 public boolean verifyaccrecitedinstitutecount() {
		 return utils.isDisplayed(accrecitedinstitutecount);
	 }
	 private By institutedescription = By.xpath("//p[contains(text(),'institute description')]");
	 public boolean verifyinstitutedescription() {
		 return utils.isDisplayed(institutedescription);
	 }
	 private By pendingcoursecount =By.xpath("//h3[@data-testid=\"dashboard-queue-value-pending-courses\"]");
	 public boolean verifypendingcoursecount() {
		 return utils.isDisplayed(pendingcoursecount);
	 }
	 private By notification=By.xpath("//button[@data-testid=\"notification-bell-button\"]");
	 public void clicknotification() {
			utils.click(notification);
		}
	 private By notificationpage =By.xpath("//span[contains(text(),'Recent notifications')]");
	 public boolean verifynotification() {
		 return utils.isDisplayed(notificationpage);
	 }
	 private By moderationheader =By.xpath("//h2[contains(text(),'Moderation & Compliance Action Queues')]");
	 public boolean verifymoderationheader() {
		 return utils.isDisplayed(moderationheader);
	 }
	//h3[@data-testid="dashboard-queue-value-institute-approvals"]
	 
	 private By instituteapprovalcount =By.xpath("//h3[@data-testid=\"dashboard-queue-value-institute-approvals\"]");
	 public boolean verifyinstituteapprovalcount() {
		 return utils.isDisplayed(instituteapprovalcount);
	 }
	 private By registerlearncard =By.xpath("//p[contains(text(),'REGISTERED LEARNER')]");
	 public boolean verifyregisterlearncard() {
		 return utils.isDisplayed(registerlearncard);
	 }
	 private By registerlearncardcount =By.xpath("//h2[@data-testid=\"dashboard-stat-value-registered-learners\"]");
	 public boolean verifyregisterlearncardcount() {
		 return utils.isDisplayed(registerlearncardcount);
	 }
	 private By registerlearncarddescription =By.xpath("//p[contains(text(),'Across')]");
	 public boolean verifyregisterlearncarddescription() {
		 return utils.isDisplayed(registerlearncarddescription);
	 }
	 private By profile=By.xpath("//span[contains(text(),'SA')]");
	 public void clickprofile() {
			utils.click(profile);
		}
	 private By adminpage =By.xpath("//p[contains(text(),'Super Admin')]");
	 public boolean verifyadminprofile() {
		 return utils.isDisplayed(adminpage);
	 }
	 private By sidebar=By.xpath("/button[@data-testid=\"sidebar-toggle-button\"]");
	 public void clicksidebar() {
			utils.click(sidebar);
		}
	 private By sidebaropen =By.xpath("//button[@data-testid=\"sidebar-toggle-button\"and@aria-expanded=\"true\"]");
	 public boolean verifysidebar() {
		 return utils.isDisplayed(sidebaropen);
	 }
	 
	 
	 
//	 private Elementutils utils;

		private By LoginLogo = By.xpath("//button[.//text()[normalize-space()='Admin']]");
		private By Username = By.xpath("//input[@placeholder=\"admin@corzaar.com\"]");
		private By Password = By.xpath("//input[@placeholder=\"Admin@123\"]");
		private By LoginBtn= By.xpath("//button[.//text()[normalize-space()='Authenticate Super-Admin']]");
		private By otppage=By.xpath("//p[contains(text(),'A two-factor authentication')]");
		private By errormsg =By.xpath("//p[text()=\"Login Failed\"]");
		private By otpfield=By.xpath("//input[@placeholder=\"123456\"]");
		private By loginAdminButton=By.xpath("//button[text()=\"Authorize Administrative Session\"]");

	/*	public Loginpage( WebDriver driver) {
				this.utils= new Elementutils(driver);
		}  */
		public boolean isLoginpageDisplayed() {
			return utils.isDisplayed(LoginLogo);
		}

		public void EnterUsername(String username) {
			utils.sendKeys(Username, username);
		}
			public void EnterPassword(String password) {
				utils.sendKeys(Password, password);
			}
			public void ClickLogin() {
				utils.click(LoginBtn);
			}

			public boolean IsOtpPageDisplayed() {
				return utils.isDisplayed(otppage);
			}
		//	@FindBy(xpath = "//button[.//text()[normalize-space()='Merchant']]") public WebElement logo;
			public void ClickLogo() {
				utils.click(LoginLogo);
			}
			public boolean IsErrorDisplayed() {
				return utils.isDisplayed(errormsg);
			}
			public void validUn() {
				utils.sendKeys(Username,"kiaqtest@gmail.com");
				
			}
			public void validPw() {
				utils.sendKeys(Password,"Admin@123");
				
			}
			public void Enterotp(String otp) {
				utils.sendKeys(otpfield, otp);
			}
			public void clickAuthrizeAdmin() {
				utils.click(loginAdminButton);
			}

}
