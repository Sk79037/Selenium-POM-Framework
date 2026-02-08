package pageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import baseClasses.PageBaseClass;

public class LandingPage extends PageBaseClass {

	//public ExtentTest logger;

	public LandingPage(WebDriver driver, ExtentTest logger) {
		super(driver, logger);

	}

	@FindBy(xpath = "//*[contains(@data-secid,'nav_moneywiz')]")
	public WebElement moneyLink;

	public MoneyPage clickMoneyLink() {
		logger.log(Status.INFO, "Clicking on MoneyLink Tab");
		moneyLink.click();
		logger.log(Status.PASS, "Clicked on Money tab");
		MoneyPage moneyPage = new MoneyPage(driver, logger);
		PageFactory.initElements(driver, moneyPage);
		return moneyPage;
	}

//	public LoginPage clickSignIn() {
//		
//		return PageFactory.initElements(driver, LoginPage.class);
//		
//	}

}
