package pageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import baseClasses.PageBaseClass;
import baseClasses.TopMenuClass;

public class MoneyPage extends PageBaseClass {
	
	public TopMenuClass topmenu;

	public MoneyPage(WebDriver driver,ExtentTest logger) {
		super(driver, logger);
		topmenu = new TopMenuClass(driver, logger);
		

	}

	@FindBy(xpath = "//*[@id=\"signin_info\"]/a[1]")
	public WebElement signinLink;

	public PortFolioLogInPage clickSignInlink() {
		logger.log(Status.INFO, "Clicking on MoneyPage Login Button: ");
		signinLink.click();
		logger.log(Status.PASS, "Clicked on MoneyPage Login Button Successfully: ");
      PortFolioLogInPage portfolioLogInPage=new PortFolioLogInPage(driver, logger);
	  PageFactory.initElements(driver, portfolioLogInPage);
	  return portfolioLogInPage;
	}

}
//*[@id="signin_info"]/a[1]