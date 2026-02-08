package baseClasses;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import pageClasses.LandingPage;
import utilities.ExtentReportManager;

public class BaseTestClass {

	public WebDriver driver;
	public ExtentReports reports = ExtentReportManager.getReportInstance();
	public ExtentTest logger;

	/************** Invoking Browser *************/
	public void invokeBrowser(String browserName) {

		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				System.setProperty("webdriver.chrome.driver",
						System.getProperty("user.dir") + "\\drivers\\chromedriver.exe");
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--start-maximized");
				options.addArguments("--disable-extensions");

				driver = new ChromeDriver(options);

			} else {
				System.setProperty("webdriver.edge.driver",
						System.getProperty("user.dir") + "\\drivers\\msedgedriver.exe");
				driver = new EdgeDriver();
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.manage().window().maximize();
	}

	/************** Open Application *************/

	public LandingPage openApplication() {
		logger.log(Status.INFO, "Opening the Website");
		driver.get("https://www.rediff.com/");
		logger.log(Status.PASS, "Successfully opened the Rediff Website");
		LandingPage landingPage = new LandingPage(driver, logger);
		PageFactory.initElements(driver, landingPage);
		return landingPage;
	}

	@AfterMethod
	public void flushReport() {
		System.out.println("Inside AfterMethod...");
		reports.flush();
		try {
			if (driver != null) {
				System.out.println("Closing browser...");
				driver.quit();
			}
		} catch (Exception e) {
			System.err.println("Driver quit failed: " + e.getMessage());
		}
	}

	/************** Wait for Page Load *************/
	public void waitForWebPageToLoad() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		int i = 0;

		while (i != 10) {
			String state = (String) js.executeScript("return document.readyState;");
			System.out.println(state);

			if (state.equals("complete"))
				break;
			else
				wait(2);
			i++;

		}

		i = 0;
		while (i != 10) {
			Long d = (Long) js.executeScript("return jQuery.active;");
			System.out.println(d);

			if (d.longValue() == 0)
				break;
			else
				wait(2);
			i++;

		}
	}

	public void wait(int time) {
		try {
			Thread.sleep(time * 1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void pressEnter() {
		Actions action = new Actions(driver);
		action.sendKeys(Keys.ENTER).perform();
	}

	/************** calender Date *************/

	// --- In baseClasses/BaseTestClass.java ---
	public void selectDateInCalendar(String date) {
	    try {
	        Date currentDate = new Date(); // Current date is used for comparison
	        SimpleDateFormat dFormat = new SimpleDateFormat("dd-MM-yyyy");

	        Date dateToSelect = dFormat.parse(date);
	        
	        // Get the day, month, and year parts of the target date
	        String day = new SimpleDateFormat("d").format(dateToSelect);
	        String monthYearTobeSelected = new SimpleDateFormat("MMMM yyyy").format(dateToSelect);

	        // Locators (MUST BE VERIFIED)
	        By titleLocator = By.cssSelector("div.dpTitleText");
	        By prevButton = By.xpath("//*[@id='datepicker']/table/tbody/tr[1]/td[2]/button");
	        By nextButton = By.xpath("//*[@id='datepicker']/table/tbody/tr[1]/td[4]/button"); // *** VERIFY THIS LOCATOR ***

	        // Check if the calendar title matches the target month/year
	        String monthYearDisplayed = driver.findElement(titleLocator).getText();
	        
	        // Use a comparison to determine if we go forward or backward
	        int compareResult = new SimpleDateFormat("MMMM yyyy").parse(monthYearDisplayed)
	                               .compareTo(new SimpleDateFormat("MMMM yyyy").parse(monthYearTobeSelected));

	        while (!monthYearTobeSelected.equals(monthYearDisplayed)) {
	            
	            if (compareResult > 0) {
	                // Current month is LATER than target month -> Go BACK (Previous month)
	                driver.findElement(prevButton).click(); 
	            } else if (compareResult < 0) {
	                // Current month is EARLIER than target month -> Go FORWARD (Next month)
	                driver.findElement(nextButton).click();
	            } else {
	                // Should not happen if loop condition is correct, but break just in case
	                break;
	            }

	            // Re-read the displayed month/year
	            monthYearDisplayed = driver.findElement(titleLocator).getText();
	            compareResult = new SimpleDateFormat("MMMM yyyy").parse(monthYearDisplayed)
	                               .compareTo(new SimpleDateFormat("MMMM yyyy").parse(monthYearTobeSelected));
	        }

	        // Once the correct month/year is displayed, click the day
	        driver.findElement(By.xpath("//td[text()='"+day+"']")).click();
	        
	        logger.log(Status.PASS, "Date selected successfully: " + date);

	    } catch (Exception e) {
	        logger.log(Status.FAIL, "Failed to select date: " + date + ". Error: " + e.getMessage());
	        throw new RuntimeException("Date selection failed", e);
	    }
	}

}
