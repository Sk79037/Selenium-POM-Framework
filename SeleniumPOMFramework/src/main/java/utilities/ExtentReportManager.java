package utilities;

import java.io.File;
import java.util.Date;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {
	
	public static  ExtentReports reports;
	public static String screenShotPath;
	
	public static ExtentReports getReportInstance() {
		
		if(reports==null) {
			reports=new ExtentReports();
			
			Date date=new Date();
			//System.out.println(date.toString());
			
			String reportFolderName=date.toString().replaceAll(" " , "-").replaceAll(":", "_");
			
			String reportPath=System.getProperty("user.dir") + "\\reports\\" + reportFolderName;
			 screenShotPath=reportPath + "\\screenshots";
			
			File file=new File(screenShotPath);
			file.mkdirs();
			
			reports.setSystemInfo("OS", "Window 10");
			reports.setSystemInfo("Envirnoment", "UAT");
			reports.setSystemInfo("Built Number", "10.8.1");
			reports.setSystemInfo("Browser", "Chrome");
			
			ExtentSparkReporter reporters=new ExtentSparkReporter(reportPath + "\\index.html");
			reporters.config().setTheme(Theme.STANDARD);
			reporters.config().setReportName("Production Test Report");
			reporters.config().setDocumentTitle("Data Diven Test Report");
			reporters.config().setEncoding("utf-8");
			
			reports.attachReporter(reporters);
			
		}
		
		return reports;
		
	}
	

}
