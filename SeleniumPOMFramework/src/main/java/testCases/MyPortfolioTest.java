package testCases;

import java.util.Hashtable;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import baseClasses.BaseTestClass;
import baseClasses.PageBaseClass;
import baseClasses.TopMenuClass;
import pageClasses.LandingPage;
import pageClasses.MoneyPage;
import pageClasses.MyPortfolioPage;
import pageClasses.PortFolioLogInPage;
import utilities.ConstantValue;
import utilities.TestDataProvider;

public class MyPortfolioTest extends BaseTestClass {

	LandingPage landingPage;
	MoneyPage moneyPage;
	PortFolioLogInPage portfolioLoginPage;
	MyPortfolioPage myPortfolioPage;
	TopMenuClass topmenu;

	@Test(dataProvider = "getOpenPortfolioTestData", groups = { "Regression", "Login" })
	public void openPortfolio(Hashtable<String, String> testData) throws InterruptedException {

		logger = reports.createTest("Login Rediff Portfolio" + testData.get("Comment"));

		invokeBrowser("Chrome");
	
		landingPage = openApplication();

		moneyPage = landingPage.clickMoneyLink();

		portfolioLoginPage = moneyPage.clickSignInlink();

		portfolioLoginPage.doLogIn(testData.get("UserName"), testData.get("Password"));

		myPortfolioPage = portfolioLoginPage.clickSubmit();

		// Thread.sleep(5000);
		myPortfolioPage.getTitle(testData.get("PageTitle"));
		myPortfolioPage.verifyTitleAfterSignIn(testData.get("ExpectedTitle"));
		topmenu = myPortfolioPage.gettopMenu();
		topmenu.signOutApplication();

	}

	@Test(dataProvider = "addPortfolioTestData", groups = { "Regression", "AddPortfolio" })
	public void addPortfolioTest(Hashtable<String, String> testData) throws InterruptedException {

		logger = reports.createTest("Create Portfolio Test" + testData.get("Comment"));

		invokeBrowser("Chrome");

		landingPage = openApplication();

		moneyPage = landingPage.clickMoneyLink();

		portfolioLoginPage = moneyPage.clickSignInlink();

		portfolioLoginPage.doLogIn(ConstantValue.userName, ConstantValue.password);

		myPortfolioPage = portfolioLoginPage.clickSubmit();
		waitForWebPageToLoad();

		myPortfolioPage.clickCreatePortfolio();
		myPortfolioPage.enterPortfolioName(testData.get("PortfolioName"));
		waitForWebPageToLoad();
		myPortfolioPage = myPortfolioPage.submitPortfolio();
		waitForWebPageToLoad();
		myPortfolioPage.isPortfolioExist(testData.get("PortfolioName"));

	}

	/*
	 * @Test(dataProvider = "addPortfolioTestData", groups = { "Regression",
	 * "DeletePortfolio" }) public void deletePortfolio(Hashtable<String, String>
	 * testData) throws InterruptedException { logger =
	 * reports.createTest("Create Portfolio Test" + testData.get("Comment"));
	 * 
	 * invokeBrowser("Chrome"); PageBaseClass pageBase = new PageBaseClass(driver,
	 * logger); PageFactory.initElements(driver, pageBase);
	 * 
	 * landingPage = openApplication();
	 * 
	 * moneyPage = landingPage.clickMoneyLink();
	 * 
	 * portfolioLoginPage = moneyPage.clickSignInlink();
	 * 
	 * portfolioLoginPage.doLogIn(ConstantValue.userName, ConstantValue.password);
	 * 
	 * myPortfolioPage = portfolioLoginPage.clickSubmit(); waitForWebPageToLoad();
	 * myPortfolioPage =
	 * myPortfolioPage.selectPortfolio(testData.get("PortfolioName"));
	 * myPortfolioPage = myPortfolioPage.deletePortfolio(); waitForWebPageToLoad();
	 * myPortfolioPage.isPortfolioDeleted(testData.get("PortfolioName"));
	 * 
	 * }
	 */

	@DataProvider
	public Object[][] addPortfolioTestData() {
		return TestDataProvider.getTestData("AddingPortfolio.xlsx", "RediffLoginTest", "addPortfolioTest");

	}

	@DataProvider
	public Object[][] getOpenPortfolioTestData() {
		return TestDataProvider.getTestData("RediffPortfolio.xlsx", "RediffLoginTest", "openPortfolio");

	}

}
