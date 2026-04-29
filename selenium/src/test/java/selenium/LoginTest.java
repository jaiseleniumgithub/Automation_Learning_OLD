package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginTest {

public static void main(String[] args) {
	
	WebDriver driver= new ChromeDriver();
	
	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
//	driver.findElement(By.id("input-email")).sendKeys("jaishankar.nagarajan05@gmail.com");
//	driver.findElement(By.xpath("//*[@id='input-password']")).sendKeys("Jai@test1");
//	driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();

	LoginPageSel login = new LoginPageSel(driver);
	login.enterUsername("jaishankar.nagarajan05@gmail.com");
	login.enterPassword("Jai@test1");
	login.clickLogin();
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='content']/h2[1]")));
	
	if(driver.getTitle().equals("My Account")) {
		System.out.println("Pass");
	} else System.out.println("Fail");
	
	System.out.println(driver.getTitle());
	Assert.assertEquals(driver.getTitle(), "My Account");
	driver.quit();
	
}
}
