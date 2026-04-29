package playwright.tests;

import org.testng.Assert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class MultipleWindows {
	
	public static void main(String[] args) {
		
		

	Browser bw = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
	BrowserContext bc = bw.newContext();
	Page pg = bc.newPage();	
	pg.navigate("https://freelance-learn-automation.vercel.app/login");
	
	Page newpg = bc.waitForPage(()->{
		pg.locator("//a[contains(@href,'facebook')]").first().click();
	});
	
	newpg.locator("//input[@name='email']").last().fill("Jai@meial.com");


	
	}
}
