package TestNG;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Browser.NewContextOptions;

public class LaunchingBrowser 
{
	public Playwright pw;
	public Browser browser;
	public BrowserContext context;
	public Page page;
	
	public void browserlaunch()
	{
		pw=Playwright.create();
		browser=pw.chromium().launch(new LaunchOptions().setHeadless(false).setSlowMo(1000));
		context=browser.newContext(new NewContextOptions().setViewportSize(null));
		page=context.newPage();
	}
	
	public void closebrowser()
	{
		page.close();
	}
}
