package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageSel {
	
	WebDriver driver;
	By userField = By.id("input-email");
	By passField = By.xpath("//*[@id='input-password']");
	By loginBtn  = By.xpath("//input[@class='btn btn-primary']");
	
	public LoginPageSel(WebDriver driver) {
			this.driver = driver;
	}
	public void enterUsername(String username) {
		driver.findElement(userField).sendKeys(username);
	}
	public void enterPassword(String password) {
		driver.findElement(passField).sendKeys(password);
	}
	public void clickLogin() {
		driver.findElement(loginBtn).click();
	}
	
}
