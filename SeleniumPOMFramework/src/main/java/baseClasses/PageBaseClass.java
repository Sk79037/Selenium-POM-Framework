package baseClasses;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import pageClasses.LandingPage;
import utilities.ExtentReportManager;

public class PageBaseClass extends BaseTestClass{

	public WebDriver driver;
	public ExtentTest logger;

	public PageBaseClass(WebDriver driver, ExtentTest logger) {
		this.driver=driver;
		this.logger=logger;
	}

	/************** Get Title 
	 * @throws IOException *************/

	public void getTitle(String expectedTitle)  {
		try {
			Assert.assertEquals(driver.getTitle(), expectedTitle);
			reportPass("Actual Title" + driver.getTitle() +"--equals to expected Title" + expectedTitle);
		} catch (Exception e) {
			reportFail(e.getMessage());
		}
		
	}
	
	
/************** Element of DropDown *************/
	
	public List getAllElementofDropDown(WebElement webElement) {
		try {
			Select select=new Select(webElement);
			List<WebElement> allElements=select.getOptions();
			return allElements;
		} catch (Exception e) {
			reportFail(e.getMessage());
		}
		return null;
	}

	/**************
	 * Reporting Function
	 * 
	 * @throws IOException
	 *************/

	/************** Accept Alert *************/
	public void acceptAlert() {
		
		try {
			Alert alert=driver.switchTo().alert();
			alert.accept();
			logger.log(Status.PASS, "Alert Accepted");
			
		} catch (Exception e) {
			reportFail(e.getMessage());
			
		}
	}
	
	/************** Cancel Alert *************/
	public void cancelAlert() {
		
		try {
			Alert alert=driver.switchTo().alert();
			alert.dismiss();
			logger.log(Status.PASS, "Alert dismissed");
			
		} catch (Exception e) {
			reportFail(e.getMessage());
			
		}
	}
	
	/************** Select Value from Dropdown *************/
	
	public void selectDropDownValue(WebElement webElement, String value) {
		
		try {
			Select select=new Select(webElement);
			select.selectByVisibleText(value);
			logger.log(Status.INFO, "Selected the value: " + value);
		} catch (Exception e) {
			reportFail(e.getMessage());
		}
		
	}
	
	/************** Reporting Failure method *************/
	
	public void reportFail(String reportString)  {
		logger.log(Status.FAIL, reportString);
		takeScreenShotOnFailure();
		Assert.fail(reportString);

	}

	/************** Report pass*************/
	
	public void reportPass(String reportString) {
		logger.log(Status.PASS, reportString);

	}
	
	/************** ScreenShot Method*************/

	public void takeScreenShotOnFailure() {

		Date currentDate = new Date();

		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
		String formattedDate = dateFormat.format(currentDate);

		String screenshotFile = formattedDate + ".png";

		File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		try {
			FileUtils.copyFile(srcFile, new File(ExtentReportManager.screenShotPath + "\\" + screenshotFile));

			// test.log(Status.INFO, "Screenshot----" +
			// test.addScreenCaptureFromPath(ExtentManager.screenShotPath + "\\" +
			// screenshotFile));

			logger.log(Status.FAIL, MarkupHelper.createLabel("Screenshot", ExtentColor.RED));
			logger.log(Status.FAIL,
					"<img src='" + ExtentReportManager.screenShotPath + "\\" + screenshotFile + "' style='width: 100%;' />");

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
		

	}


