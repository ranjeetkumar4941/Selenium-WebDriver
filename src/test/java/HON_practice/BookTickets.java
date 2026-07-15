package HON_practice;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BookTickets {
	WebDriver driver;
	ExtentSparkReporter sparkReporter;
	ExtentReports report;
	ExtentTest test;

	@Test
	public void f() throws InterruptedException {
		test = report.createTest("Book_Tickets");
		driver.findElement(By.name("booktickets")).click();
		driver.findElement(By.cssSelector("button[value='India vs Pakistan']")).click();

		driver.findElement(By.id("name")).sendKeys("Raj");
		Thread.sleep(1000);
		driver.findElement(By.id("next1")).click();

		driver.findElement(By.name("phonenumber")).sendKeys("9874563214");
		Thread.sleep(1000);
		driver.findElement(By.id("next2")).click();

		driver.findElement(By.cssSelector("input[placeholder=\"Ex. john@abc.com\"]")).sendKeys("raj21@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("next3")).click();

		driver.findElement(By.cssSelector("mat-select[formcontrolname=\"tickets\"]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("mat-option-2")).click();

		driver.findElement(By.name("submitbutton")).click();

		String msg = driver.findElement(By.xpath("//h2[text()='Thank You!']")).getText();

		SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(msg, "Thank You!");
		softAssert.assertAll();
	}

	@AfterMethod
	public void afterMethod(ITestResult result) throws IOException {
		if(result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, MarkupHelper.createLabel(result.getName()+" has passed the test", ExtentColor.GREEN));
			
			TakesScreenshot snap = (TakesScreenshot)driver;
			File source = snap.getScreenshotAs(OutputType.FILE);
			String path = System.getProperty("user.dir") + "/extent/BookTickets/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";
			FileUtils.copyFile(source, new File(path));
			
			test.addScreenCaptureFromPath(path);
			
		}else if(result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, MarkupHelper.createLabel(result.getName()+" has failed the test", ExtentColor.GREEN));
			test.fail(result.getThrowable());
			
			TakesScreenshot snap = (TakesScreenshot)driver;
			File source = snap.getScreenshotAs(OutputType.FILE);
			String path = System.getProperty("user.dir") + "/extent/BookTickets/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";
			FileUtils.copyFile(source, new File(path));
			
			test.addScreenCaptureFromPath(path);
			
		}else if(result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, MarkupHelper.createLabel(result.getName()+" has skipped the test", ExtentColor.GREEN));
			TakesScreenshot snap = (TakesScreenshot)driver;
			File source = snap.getScreenshotAs(OutputType.FILE);
			String path = System.getProperty("user.dir") + "/extent/BookTickets/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";
			FileUtils.copyFile(source, new File(path));
			
			test.addScreenCaptureFromPath(path);
		}
	}

	@BeforeClass
	public void beforeClass() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://lkmdemoaut.accenture.com/AccenSportz/#/");

		String path = System.getProperty("user.dir") + "/extent/BookTickets/"
				+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".html";

		report = new ExtentReports();
		sparkReporter = new ExtentSparkReporter(path);
		report.attachReporter(sparkReporter);
		
		report.setSystemInfo("User", "Localhost");
		report.setSystemInfo("OS", "Window");
		report.setSystemInfo("Stream", "QE");
		
		sparkReporter.config().setDocumentTitle("AccenSportz");
		sparkReporter.config().setReportName("Book Tickets");
		sparkReporter.config().setTheme(Theme.DARK);
	}

	@AfterClass
	public void afterClass() {
//		report.flush();
//		driver.quit();
	}

}
