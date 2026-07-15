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
import org.openqa.selenium.firefox.FirefoxDriver;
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

public class FantasySports {
	WebDriver driver;
	ExtentSparkReporter sparkReporter;
	ExtentReports report;
	ExtentTest test;
  @Test
  public void f() throws InterruptedException {
	  test = report.createTest("Fantasy_Sports");
	  driver.findElement(By.id("fantasysports")).click();
	  WebElement virat = driver.findElement(By.xpath("//div[text()='Virat Kohli']"));
	  
	  WebElement Rohit = driver.findElement(By.xpath("//div[text()='Rohit Sharma']"));
	  WebElement gayle = driver.findElement(By.xpath("//div[text()='Chris Gayle']"));
	  WebElement sachin = driver.findElement(By.xpath("//div[text()='Sachin Tendulkar']"));
	  
	  WebElement target = driver.findElement(By.id("team"));
	  
	  Actions action = new Actions(driver);
	  action.dragAndDrop(virat, target).build().perform();
	  Thread.sleep(1000);
	  action.dragAndDrop(Rohit, target).build().perform();
	  Thread.sleep(1000);
	  action.dragAndDrop(gayle, target).build().perform();
	  Thread.sleep(1000);
	  action.dragAndDrop(sachin, target).build().perform();
	  
	  driver.findElement(By.id("submit1")).click();
	  
	  String msg = driver.findElement(By.xpath("//h2[text()='Thank You!']")).getText();
	  
	  Assert.assertEquals("Thank You!", msg);
  }
  @AfterMethod
  public void afterMethod(ITestResult result) throws IOException {
	  if(result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, MarkupHelper.createLabel(result.getName()+" has passed the test", ExtentColor.GREEN));
			
			TakesScreenshot snap = (TakesScreenshot)driver;
			File source = snap.getScreenshotAs(OutputType.FILE);
			String path = System.getProperty("user.dir") + "/extent/FantasySports/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";
			FileUtils.copyFile(source, new File(path));
			
			test.addScreenCaptureFromPath(path);
			
		}else if(result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, MarkupHelper.createLabel(result.getName()+" has failed the test", ExtentColor.GREEN));
			test.fail(result.getThrowable());
			
			TakesScreenshot snap = (TakesScreenshot)driver;
			File source = snap.getScreenshotAs(OutputType.FILE);
			String path = System.getProperty("user.dir") + "/extent/FantasySports/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";
			FileUtils.copyFile(source, new File(path));
			
			test.addScreenCaptureFromPath(path);
			
		}else if(result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, MarkupHelper.createLabel(result.getName()+" has skipped the test", ExtentColor.GREEN));
			TakesScreenshot snap = (TakesScreenshot)driver;
			File source = snap.getScreenshotAs(OutputType.FILE);
			String path = System.getProperty("user.dir") + "/extent/FantasySports/"
					+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".png";
			FileUtils.copyFile(source, new File(path));
			
			test.addScreenCaptureFromPath(path);
		}
  }

  @BeforeClass
  public void beforeClass() {
	  driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://lkmdemoaut.accenture.com/AccenSportz/#/");

		String path = System.getProperty("user.dir") + "/extent/FantasySports/"
				+ new SimpleDateFormat("dd-mm-yyyy-hh-mm-ss").format(new Date()) + ".html";

		report = new ExtentReports();
		sparkReporter = new ExtentSparkReporter(path);
		report.attachReporter(sparkReporter);
		
		report.setSystemInfo("User", "Localhost");
		report.setSystemInfo("OS", "Window");
		report.setSystemInfo("Stream", "QE");
		
		sparkReporter.config().setDocumentTitle("AccenSportz");
		sparkReporter.config().setReportName("Fantasy Sports");
		sparkReporter.config().setTheme(Theme.DARK);
  
  }

  @AfterClass
  public void afterClass() {
	  report.flush();
	  driver.quit();
  }

}
