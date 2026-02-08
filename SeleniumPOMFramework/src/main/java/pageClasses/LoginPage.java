package pageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

import baseClasses.PageBaseClass;
import baseClasses.TopMenuClass;

public class LoginPage extends PageBaseClass{
	
	public TopMenuClass topmenu;
	
	public LoginPage(WebDriver driver,ExtentTest logger) {
		super(driver, logger);
		
		topmenu=PageFactory.initElements(driver, TopMenuClass.class);
	}
	
	public void doLogIn() {
		
	}
	
	public TopMenuClass getTopMenu() {
		return topmenu;
	}

}
