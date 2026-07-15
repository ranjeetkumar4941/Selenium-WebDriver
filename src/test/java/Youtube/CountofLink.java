package Youtube;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CountofLink {
	WebDriver driver;
	
  @Test
  public void f() {
	  List <WebElement> allLinks = driver.findElements(By.tagName("a"));
	  int linkCount = allLinks.size();
	  System.out.println("Count of Link : "+linkCount);
	  for(WebElement el: allLinks) {
		  String text = el.getText();
		  String link = el.getAttribute("href");
		  System.out.println(text+" : "+link);
	  }
	  
  }
  @BeforeClass
  public void beforeClass() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://lkmdemoaut.accenture.com/AccenSportz/#/");
  }

  @AfterClass
  public void afterClass() {
	  driver.quit();
  }

}
