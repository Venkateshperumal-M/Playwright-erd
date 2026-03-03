package Browser;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Playwright;

public class OpencloseBrowser 
{
	public Playwright pw;
	public Browser browser;
	public BrowserContext context;
	public Page page;
	
	public void open()
	{
		pw=Playwright.create();
		browser=pw.chromium().launch(new LaunchOptions().setHeadless(false).setSlowMo(1000));
		context=browser.newContext(new NewContextOptions().setScreenSize(100,300));
	
		page=context.newPage();
	}
	
	public void close()
	{
		browser.close();
		pw.close();
	}
}
