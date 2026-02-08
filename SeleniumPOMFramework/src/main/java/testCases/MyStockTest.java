package testCases;

import java.util.Hashtable;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import baseClasses.BaseTestClass;
import baseClasses.PageBaseClass;
import baseClasses.TopMenuClass;
import pageClasses.LandingPage;
import pageClasses.MoneyPage;
import pageClasses.MyPortfolioPage;
import pageClasses.PortFolioLogInPage;
import utilities.ConstantValue;
import utilities.TestDataProvider;

public class MyStockTest extends BaseTestClass {

	LandingPage landingPage;
	MoneyPage moneyPage;
	PortFolioLogInPage portfolioLoginPage;
	MyPortfolioPage myPortfolioPage;
	TopMenuClass topmenu;

	@Test(dataProvider = "addStockTestData")
	public void AddStockTest(Hashtable<String, String> testData) throws InterruptedException {
		logger = reports
				.createTest("Add Stock in: " + testData.get("PortfolioName") + " - Stock Name" + testData.get("StockName"));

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
		myPortfolioPage.clickAddStock();
		myPortfolioPage.enterStockName(testData.get("StockName"));
		myPortfolioPage.clickCalenderBtn();
		selectDateInCalendar("20-10-2025");
		myPortfolioPage.enterStockQuantity(testData.get("Quantity"));
		myPortfolioPage.enterStockPrice(testData.get("StockPrice"));
		myPortfolioPage=myPortfolioPage.submitStock();
		waitForWebPageToLoad();
		myPortfolioPage.verifyStock(testData.get("StockName"));
		

	}

	@DataProvider
	public Object[][] addStockTestData() {
		return TestDataProvider.getTestData("RediffPortfolioLaunch.xlsx", "StockTestData", "AddStockTest");

	}
}
