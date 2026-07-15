package HON_practice;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ScreenShotWithReport {
	WebDriver driver;
	ExtentReports report;
	ExtentSparkReporter sparkreporter;
	ExtentTest test;

	@BeforeClass
	public void beforeClass() {

		String path = System.getProperty("user.dir") + "/extent/"
				+ new SimpleDateFormat("DD-MM-YYYY-hh-mm-ss").format(new Date()) + ".html";

		report = new ExtentReports();
		sparkreporter = new ExtentSparkReporter(path);

		report.attachReporter(sparkreporter);

		report.setSystemInfo("User", "Localhost");
		report.setSystemInfo("OS", "Window");

		sparkreporter.config().setDocumentTitle("Screenshot Demo");
		sparkreporter.config().setReportName("Accensportz");
		sparkreporter.config().setTheme(Theme.DARK);

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://lkmdemoaut.accenture.com/AccenSportz/#/");
	}

	@Test
	public void f() {
		test = report.createTest("AccenSportz");
		test.log(Status.INFO, MarkupHelper.createLabel("Test is running", ExtentColor.BROWN));

	}
	@Test
	public void f2() {
		test = report.createTest("Fail test");
		test.log(Status.INFO, MarkupHelper.createLabel("Test is running", ExtentColor.BROWN));
		Assert.fail();
	}
	
	

	@AfterMethod
	public void afterMethod(ITestResult result) throws IOException {
		if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, MarkupHelper.createLabel(result.getName() + " is pass", ExtentColor.GREEN));
			TakesScreenshot snapshot = (TakesScreenshot) driver;
			File source = snapshot.getScreenshotAs(OutputType.FILE);

			String path = System.getProperty("user.dir") + "/extent/Screentshot/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";
			FileUtils.copyFile(source, new File(path));
			test.addScreenCaptureFromPath(path);
		} else if (result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, MarkupHelper.createLabel(result.getName() + " is Fail", ExtentColor.RED));
			test.fail(result.getThrowable());
			TakesScreenshot snapShot = (TakesScreenshot) driver;
			File source = snapShot.getScreenshotAs(OutputType.FILE);
			String path = System.getProperty("user.dir") + "/extent/Screentshot/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";
			FileUtils.copyFile(source, new File(path));
			test.addScreenCaptureFromPath(path);
		} else if (result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, MarkupHelper.createLabel(result.getName() + " is Skip", ExtentColor.YELLOW));
			TakesScreenshot snapshot = (TakesScreenshot) driver;
			File source = snapshot.getScreenshotAs(OutputType.FILE);
			String path = System.getProperty("user.dir") + "/extent/screenshot/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";
			
			FileUtils.copyFile(source, new File(path));
			test.addScreenCaptureFromPath(path);
		}
	}

	@AfterClass
	public void afterClass() {
		report.flush();
	}

}
