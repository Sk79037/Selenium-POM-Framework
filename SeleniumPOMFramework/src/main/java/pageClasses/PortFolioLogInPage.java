package pageClasses;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import baseClasses.PageBaseClass;
import baseClasses.TopMenuClass;

public class PortFolioLogInPage extends PageBaseClass {
	
	public TopMenuClass topmenu;
	
	public PortFolioLogInPage(WebDriver driver,ExtentTest logger) {
		super(driver, logger);
		topmenu = new TopMenuClass(driver, logger);
	}

	@FindBy(id = "useremail")
	public WebElement useremail_TextBox;

	@FindBy(id = "userpass")
	public WebElement userPassword_TextBox;

	@FindBy(id = "loginsubmit")
	public WebElement submitButton;

	public void doLogIn(String userName, String password){
//	    System.out.println("Please solve the CAPTCHA manually...");
//	    Thread.sleep(10000); // wait for you to enter captcha

	    // Type username and password using JavaScript
		logger.log(Status.INFO, "Entering Login Credentials: ");
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript(
	        "document.getElementById('useremail').value='" + userName + "';" +
	        "document.getElementById('userpass').value='" + password + "';"
	    );

	    logger.log(Status.PASS, "UserName: " +userName+" & "+ "Password:" +password+ "entered Successfully: ");
	}


//	public void wait(int time) {
//		try {
//			Thread.sleep(time * 1000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//	}

	public MyPortfolioPage clickSubmit() throws InterruptedException {

		Thread.sleep(Duration.ofSeconds(20));
		logger.log(Status.INFO, "Submitting credentials: ");
		submitButton.click();
		logger.log(Status.PASS, "Login Successful: ");
		MyPortfolioPage myPortfolioPage=new MyPortfolioPage(driver, logger);

		PageFactory.initElements(driver, myPortfolioPage);
		return myPortfolioPage;

	}

}
