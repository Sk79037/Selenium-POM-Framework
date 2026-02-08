package pageClasses;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import baseClasses.PageBaseClass;
import baseClasses.TopMenuClass;
import net.bytebuddy.asm.MemberSubstitution.FieldValue;

public class MyPortfolioPage extends PageBaseClass {

	public TopMenuClass topmenu;

	public MyPortfolioPage(WebDriver driver, ExtentTest logger) {
		super(driver, logger);

		topmenu = new TopMenuClass(driver, logger);
	}

	@FindBy(id = "createPortfolio")
	public WebElement createPortfolio_btn;

	@FindBy(id = "create")
	public WebElement portfolioTextBox;

	@FindBy(id = "createPortfolioButton")
	public WebElement submitPortfolio_btn;

	@FindBy(id = "portfolioid")
	public WebElement myPortfolioList;

	@FindBy(id = "deletePortfolio")
	public WebElement deletePortfolio_Btn;

	@FindBy(id = "addStock")
	public WebElement addStock_btn;

	@FindBy(id = "addstockname")
	public WebElement stockName_TextBox;

	@FindBy(id = "addstockqty")
	public WebElement stockQuantity_TextBox;

	@FindBy(id = "addstockprice")
	public WebElement stockPrice_TextBox;

	@FindBy(id = "addStockButton")
	public WebElement SubmitStock_btn;

	@FindBy(id = "stock")
	public WebElement StockTable;

	@FindBy(id = "stockPurchaseDate")
	public WebElement calender_btn;

	@FindBy(xpath = "//*[@id='ajax_listOfOptions']/div[1]")
	public WebElement stockValue;

	public void clickCalenderBtn() {
		calender_btn.click();
	}

	public void verifyStock(String StockName) {
	    boolean flag = false;
	    
	    // Normalize the stock name we are searching for (e.g., "Bosch Ltd" -> "BOSCH LTD")
	    String normalizedSearchName = StockName.toUpperCase().trim();
	    
	    try {
	        // Find all rows in the stock table
	        List<WebElement> tableRows = StockTable.findElements(By.xpath(".//tbody/tr"));

	        for (WebElement row : tableRows) {
	            List<WebElement> tableColumns = row.findElements(By.tagName("td"));

	            for (WebElement column : tableColumns) {
	                
	                // Get the cell text and normalize it (e.g., "Bosch Ltd." -> "BOSCH LTD.")
	                String columnText = column.getText().toUpperCase().trim();
	                
	                // Use 'contains' to handle potential trailing characters/punctuation (like a dot)
	                if (columnText.contains(normalizedSearchName)) {
	                    flag = true;
	                    logger.log(Status.INFO, "Found stock in table: " + column.getText());
	                    break; // Found the stock, exit inner loop
	                }
	            }
	            if (flag) {
	                break; // Found the stock, exit outer loop
	            }
	        }

	        // Assertion: If flag is false, the assertion fails with the descriptive message.
	        Assert.assertTrue(flag, "Given Stock : " + StockName + " is not present in this Portfolio");
	        
	        // IMPORTANT: The PASS message should only log if the assertion succeeds (i.e., flag is true).
	        logger.log(Status.PASS, "Successfully verified Stock : " + StockName + " is present in the Portfolio.");
	        
	    } catch (AssertionError e) {
	        // Catch the AssertionError thrown by Assert.assertTrue and report the failure
	        reportFail(e.getMessage());
	        throw e; // Re-throw to ensure TestNG marks the test as FAILED
	        
	    } catch (Exception e) {
	        // Catch any other unexpected exceptions (like stale elements, etc.)
	        reportFail("An unexpected error occurred during verification: " + e.getMessage());
	    }
	}

	public MyPortfolioPage submitStock() {
		try {
			SubmitStock_btn.click();
			logger.log(Status.PASS, "Stock Added Successfully");
		} catch (Exception e) {
			reportFail(e.getMessage());
		}

		MyPortfolioPage myPortfolioPage = new MyPortfolioPage(driver, logger);
		PageFactory.initElements(driver, myPortfolioPage);
		return myPortfolioPage;
	}

	public void enterStockPrice(String price) {
		try {
			stockPrice_TextBox.sendKeys(price);
			logger.log(Status.PASS, "Price entered Successfully");
		} catch (Exception e) {
			reportFail(e.getMessage());
		}
	}

	public void enterStockQuantity(String quantity) {

		try {
			stockQuantity_TextBox.sendKeys(quantity);
			logger.log(Status.PASS, "Stock Quantity Entered");
		} catch (Exception e) {
			reportFail(e.getMessage());
		}
	}

	// Updated method to robustly handle the stock autocomplete dropdown
	public void enterStockName(String stock) {
	    // Locator for the parent container of all stock suggestions
	    By dropdownContainerLocator = By.id("ajax_listOfOptions"); 
	    // Locator for the specific desired stock suggestion element within the container
	    By specificStockLocator = By.xpath("//*[@id='ajax_listOfOptions']/div[contains(text(), '" + stock + "')]");
	    
	    // Set up an explicit wait object
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // Increased wait time for stability

	    try {
	        // 1. Enter the stock name
	        stockName_TextBox.sendKeys(stock);
	        logger.log(Status.INFO, "Entered stock name: " + stock);

	        // 2. Wait for the specific stock option to become visible and clickable
	        WebElement stockOption = wait.until(ExpectedConditions.visibilityOfElementLocated(specificStockLocator));
	        wait.until(ExpectedConditions.elementToBeClickable(stockOption));

	        // 3. Click the desired stock option
	        stockOption.click();

	        logger.log(Status.PASS, "Stock successfully selected: " + stock);

	    } catch (Exception e) {
	        // If the wait times out or any other exception occurs
	        reportFail("Failed to select stock: " + stock + ". The stock option was not found or clickable.");
	        throw new AssertionError("Failed to select stock: " + stock, e); // Re-throw as AssertionError to fail the TestNG test
	    }
	}
	
	



	public void clickAddStock() {

		try {

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("document.getElementById('addStock').click();");
			// addStock_btn.click();
			logger.log(Status.PASS, "Clicked on Add stock button");
		} catch (Exception e) {
			reportFail(e.getMessage());
			logger.log(Status.FAIL, "Unable to click add stock button");
		}

	}

	public MyPortfolioPage deletePortfolio() {

		try {
			deletePortfolio_Btn.click();
			acceptAlert();
			logger.log(Status.INFO, "Deleted portfolio");
		} catch (Exception e) {
			reportFail(e.getMessage());
		}

		MyPortfolioPage myPortfolioPage = new MyPortfolioPage(driver, logger);
		PageFactory.initElements(driver, myPortfolioPage);
		return myPortfolioPage;
	}

	public MyPortfolioPage selectPortfolio(String value) {
		selectDropDownValue(myPortfolioList, value);

		MyPortfolioPage myPortfolioPage = new MyPortfolioPage(driver, logger);
		PageFactory.initElements(driver, myPortfolioPage);
		return myPortfolioPage;
	}

	public void isPortfolioExist(String portfoilo) {
		boolean flag = false;
		try {
			List<WebElement> allOptions = getAllElementofDropDown(myPortfolioList);
			for (WebElement options : allOptions) {
				if (options.getText().equalsIgnoreCase(portfoilo)) {
					flag = true;

				} else {
					flag = false;
				}

			}
			Assert.assertTrue(flag);
			logger.log(Status.PASS, "Given Portfolio:" + portfoilo + "is present in list");
		} catch (Exception e) {
			reportFail(e.getMessage());
		}
	}

	public void isPortfolioDeleted(String portfoilo) {
		boolean flag = false;
		try {
			List<WebElement> allOptions = getAllElementofDropDown(myPortfolioList);
			for (WebElement options : allOptions) {
				if (!options.getText().equalsIgnoreCase(portfoilo)) {
					flag = true;

				} else {
					flag = false;
				}

			}
			Assert.assertTrue(flag);
			logger.log(Status.PASS, "Given Portfolio:" + portfoilo + "is not present in list");
		} catch (Exception e) {
			reportFail(e.getMessage());
		}
	}

	public void clickCreatePortfolio() {

		try {
			createPortfolio_btn.click();
			logger.log(Status.PASS, "Clicked on Create New Portfolio Name");
		} catch (Exception e) {
			reportFail(e.getMessage());
			logger.log(Status.FAIL, "Failed to click Portfolio Button");
		}

	}

	public void enterPortfolioName(String portfolioName) {
		portfolioTextBox.clear();

		portfolioTextBox.sendKeys(portfolioName);
		logger.log(Status.INFO, "Portfolio name entered" + portfolioName);

	}

	public MyPortfolioPage submitPortfolio() {
		try {
			submitPortfolio_btn.click();
			logger.log(Status.PASS, "Portfolio Submitted Successfully");
		} catch (Exception e) {
			reportFail(e.getMessage());
			logger.log(Status.FAIL, "Portfolio submittion failed");
		}

		MyPortfolioPage myPortfolioPage = new MyPortfolioPage(driver, logger);
		PageFactory.initElements(driver, myPortfolioPage);
		return myPortfolioPage;

	}

//	public void verifyMoneyBiz() {
//		
//	}

	public void verifyTitleAfterSignIn(String expectedTitle) {
		try {
			String actualTitle = driver.getTitle();
			Assert.assertEquals(actualTitle, expectedTitle);
			reportPass("Login successful. Page title matched: '" + actualTitle + "'");
		} catch (AssertionError e) {
			reportFail("Login failed. Expected: '" + expectedTitle + "' but found: '" + driver.getTitle() + "'");
		} catch (Exception e) {
			reportFail("An unexpected error occurred while verifying title: " + e.getMessage());
		}
	}

	public TopMenuClass gettopMenu() {
		return topmenu;
	}
}
