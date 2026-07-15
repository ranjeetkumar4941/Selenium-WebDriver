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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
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

public class RegistrationPage {
	WebDriver driver;
	ExtentReports report;
	ExtentSparkReporter sparkReport;
	ExtentTest test;

	@Test
	public void f() {
		test = report.createTest("Registration");
		driver.findElement(By.id("playerregistrationlink")).click();

		driver.findElement(By.id("firstname")).sendKeys("Ranjeet");
		driver.findElement(By.cssSelector("input[formcontrolname=\"lastname\"]")).sendKeys("Kumar");
		driver.findElement(By.id("Date")).sendKeys("04/23/2026");
		driver.findElement(By.id("phonenumber")).sendKeys("9876352419");
		driver.findElement(By.name("email")).sendKeys("Ran.jeet30@gmail.com");
		driver.findElement(By.id("mat-radio-2-input")).click();
		driver.findElement(By.name("selectage")).click();
		driver.findElement(By.xpath("//mat-option[@id='two']")).click();
		WebElement weight = driver.findElement(By.cssSelector("input[type='range']"));

		Actions actions = new Actions(driver);
		actions.clickAndHold(weight).moveByOffset(0, 4).release().build().perform();

		driver.findElement(By.id("multisport")).click();
		driver.findElement(By.xpath("//span[text()='Football']")).click();
		driver.findElement(By.xpath("//span[text()='Cricket']")).click();
		driver.findElement(By.tagName("body")).click();

		driver.findElement(By.cssSelector("input[type=\"file\"]"))
				.sendKeys("C:\\Users\\ranje\\Downloads\\Screenshot 2026-03-12 232401.png");
		driver.findElement(By.name("address")).sendKeys("India");
		driver.findElement(By.cssSelector("input[formcontrolname=\"zipcode\"]")).sendKeys("8888");
		driver.findElement(By.cssSelector("input[type='checkbox']")).click();
		driver.findElement(By.name("submitbutton")).click();
		String msg = driver.findElement(By.className("registrationsuccess")).getText();
		Assert.assertEquals(msg, "Registration Successfull !");
	}

	@AfterMethod
	public void afterMethod(ITestResult result) throws IOException {
		if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, MarkupHelper.createLabel(result.getName() + " is pass", ExtentColor.GREEN));
			TakesScreenshot snapshot = (TakesScreenshot) driver;
			File source = snapshot.getScreenshotAs(OutputType.FILE);
			String path = System.getProperty("user.dir") + "/extent/register/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";

			FileUtils.copyFile(source, new File(path));
			test.addScreenCaptureFromPath(path);
		} else if (result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, MarkupHelper.createLabel(result.getName() + " is Fail", ExtentColor.RED));
			test.fail(result.getThrowable());

			TakesScreenshot snapshot = (TakesScreenshot) driver;
			File source = snapshot.getScreenshotAs(OutputType.FILE);
			String path = System.getProperty("user.dir") + "/extent/register/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";

			FileUtils.copyFile(source, new File(path));
			test.addScreenCaptureFromPath(path);
		} else if (result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, MarkupHelper.createLabel(result.getName() + " is skip", ExtentColor.YELLOW));
			TakesScreenshot snapshot = (TakesScreenshot) driver;
			File source = snapshot.getScreenshotAs(OutputType.FILE);
			String path = System.getProperty("user.dir") + "/extent/register/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";

			FileUtils.copyFile(source, new File(path));
			test.addScreenCaptureFromPath(path);
		}
	}

	@BeforeClass
	public void beforeClass() {

		String path = System.getProperty("user.dir") + "/extent/register/"
				+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".html";

		report = new ExtentReports();
		sparkReport = new ExtentSparkReporter(path);
		report.attachReporter(sparkReport);

		report.setSystemInfo("User", "Localhost");
		report.setSystemInfo("OS", path);

		sparkReport.config().setDocumentTitle("AccenSportz-Register");
		sparkReport.config().setReportName("Registration Page");
		sparkReport.config().setTheme(Theme.DARK);

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://lkmdemoaut.accenture.com/AccenSportz/#/");
	}

	@AfterClass
	public void afterClass() {
		
//		report.flush();
//		driver.quit();
	}

}
