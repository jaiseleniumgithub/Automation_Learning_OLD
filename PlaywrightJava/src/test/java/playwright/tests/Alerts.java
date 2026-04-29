package playwright.tests;

import org.testng.Assert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class Alerts {
	
	public static void main(String[] args) {

	Browser bw = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	Page pg = bw.newPage();
	pg.navigate("https://testpages.herokuapp.com/styled/alerts/alert-test.html");
	pg.onDialog(dialog ->{
		String msg = dialog.message();
		Assert.assertEquals(msg, "I am a confirm alert");
		dialog.accept();
	});
	pg.locator("#confirmexample").click();


	
	}
}
