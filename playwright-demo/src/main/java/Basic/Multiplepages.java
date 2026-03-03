package Basic;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;

public class Multiplepages
{
	public static void main(String[] args) 
	{
		Playwright pw=Playwright.create();
	 
		Browser browser=pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	 
		BrowserContext context=browser.newContext(new NewContextOptions().setViewportSize(null).setRecordVideoDir(Paths.get("C:\\Users\\venkatesh\\Videos\\Playwright recordings")));
		
		Page page1=context.newPage();
		
		page1.navigate("https://www.youtube.com/");
		
		System.out.println(page1.url());
		
		Page page2=context.newPage();
		
		page2.navigate("https://www.facebook.com/");
		
		System.out.println(page2.url());
		
		page1.locator("//*[@id=\"center\"]/yt-searchbox/div[1]/form/input").fill("tamil songs");
	}
}