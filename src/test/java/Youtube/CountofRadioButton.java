package Youtube;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CountofRadioButton {
	WebDriver driver;
	
  @Test
  public void f() {
	  List <WebElement> all = driver.findElements(By.xpath("//input[@type='radio']"));
	  int allcount = all.size();
	  System.out.println("All radio button: "+allcount);
  }
  @BeforeClass
  public void beforeClass() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://lkmdemoaut.accenture.com/AccenSportz/#/webelements/form");
  }

  @AfterClass
  public void afterClass() {
	  driver.quit();
  }

}
