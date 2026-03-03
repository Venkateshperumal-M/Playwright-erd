package Basic;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ShoppersStack 
{
	public static void main(String[] args) throws InterruptedException 
	{
		String random="user "+System.currentTimeMillis();
		Playwright pw=Playwright.create();
		Browser browser=pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		BrowserContext context=browser.newContext(new NewContextOptions().setViewportSize(null));//.setRecordVideoDir(Paths.get("C:\\Users\\venkatesh\\Videos\\Playwright recordings")));
		System.setProperty("PWDEBUG", "1");

		Page page=context.newPage();
		page.navigate("https://www.shoppersstack.com/");
		System.out.println(page.url());
		
		page.locator("#loginBtn").click();

		page.locator("input[name='Email']").fill(random);
		page.locator("input[name='Password']").fill("12345");
		
		page.locator("#vertical-tab-1").click();
		page.locator("#vertical-tab-2").click();
		
		page.goBack();
		//page.pause();
		
		page.locator("a[name='men']").hover();
		page.locator("(//a[text()='Shirts'])[1]").click();
		
		page.locator("a[name='home']").hover();
				
		page.locator("(//button[text()='add to cart'])[2]").click();
		
		Locator email=page.locator("input[name='Email']");
		email.fill(random);
		
		Locator pass=page.locator("input[name='Password']");
		pass.fill("12345");
		
		page.locator("//button[@aria-label='toggle password visibility']").click();
		
		pass.click();
		
		page.keyboard().press("Control+A");
		page.keyboard().press("Control+C");
				
		email.click();
				
		page.keyboard().press("Control+A");		
		page.keyboard().press("Control+V");
		
		page.close();
	}	
}
