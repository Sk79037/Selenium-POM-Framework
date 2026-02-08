package pageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import baseClasses.PageBaseClass;
import baseClasses.TopMenuClass;

public class LogOutPage extends PageBaseClass{

	public TopMenuClass topmenu;
	
	public LogOutPage(WebDriver driver,ExtentTest logger) {
		super(driver, logger);
	}
	
	@FindBy(xpath="//*[@id=\"wrapper\"]/div[1]/div/a")
	public WebElement loginAgainLink;
	
	public PortFolioLogInPage clickLoginAgain() {
		logger.log(Status.INFO, "Clicking on Login Again Button: ");
		loginAgainLink.click();
		logger.log(Status.PASS, "Clicked on Login Again Button Successfully: ");
		PortFolioLogInPage portFolioLogInPage=new PortFolioLogInPage(driver, logger);
		PageFactory.initElements(driver, portFolioLogInPage);
		return portFolioLogInPage;
	}
	
}
