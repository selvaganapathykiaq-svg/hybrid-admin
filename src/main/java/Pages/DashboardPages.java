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
