package playwright.tests;

import java.nio.file.Paths;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class ParallelRunTestng {
	Playwright playwright;
	Browser browser;
	Page page;	
	
	@Parameters("browserName")
	@BeforeMethod
	public void setup(@Optional("chrome") String browserName) {
		playwright = Playwright.create();
		BrowserType BrowserType = null;
		if(browserName.equalsIgnoreCase("chrome")) {
			BrowserType = playwright.chromium();
		}
		else if (browserName.equalsIgnoreCase("firefox")) {
			BrowserType = playwright.firefox();
		}
		else if (browserName.equalsIgnoreCase("Safari")) {
			BrowserType = playwright.webkit();
		}
		
		browser = BrowserType.launch(new BrowserType.LaunchOptions().setHeadless(false));
		page = browser.newPage();
	}

	@Test
	public void login() {

		page.navigate("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("E-Mail Address")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("E-Mail Address"))
				.fill("jaishankar.nagarajan05@gmail.com");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("E-Mail Address")).press("Tab");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("Testuser@1");
		page.getByText("E-Mail Address Password").click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Desktops").setExact(true)).click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Mac (1)")).click();

	}
	@AfterMethod
	public void Close() {
		page.close();
		browser.close();
		playwright.close();
}
}
