package playwright.tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class PageLoad {

	public static void main(String[] args) {

		/*
		 * Playwright Pw = Playwright.create(); BrowserType Bt = Pw.chromium(); //
		 * BrowserType Bt = Pw.firefox(); Browser Br = Bt.launch(new
		 * BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
		 */
		Browser Br = null;
		Page pg = null;
		try {
			Br = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

			pg = Br.newPage();
			pg.navigate("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
			PlaywrightAssertions.assertThat(pg).hasTitle("Account Login");
		//	pg.locator("#input-email").fill("jaishankar.nagarajan05@gmail.com");
			pg.locator("xpath=//input[@name='email']").fill("jaishankar.nagarajan05@gmail.com");
			pg.getByPlaceholder("Password").fill("Testuser@1");
			pg.pause();
			pg.locator("css=input[type='submit']").click();
			pg.waitForTimeout(5000);

		} finally {
			pg.close();
			Br.close();
		}
	}
}
