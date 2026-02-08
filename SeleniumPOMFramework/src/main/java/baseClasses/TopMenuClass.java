package baseClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

import pageClasses.LogOutPage;

public class TopMenuClass extends PageBaseClass {
	
	public TopMenuClass(WebDriver driver, ExtentTest logger) {
		super(driver, logger);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="/html/body/div[2]/div[1]/span[11]/a")
	public WebElement myPortfolioLink;
	
	@FindBy(xpath="//*[@id=\"signin_info\"]/a")
	public WebElement signoutlink;
	
	public LogOutPage signOutApplication() {
		signoutlink.click();
		LogOutPage logOutPage=new LogOutPage(driver, logger);
	    PageFactory.initElements(driver, logOutPage);
		return logOutPage;
		
	}

}
