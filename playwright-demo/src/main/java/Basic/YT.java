package Basic;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.ScreenshotOptions;
import com.microsoft.playwright.Playwright;

public class YT
{
	public static void main(String[] args) throws InterruptedException 
	{
		Playwright pw=Playwright.create();
		
		Browser browser=pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		BrowserContext context=browser.newContext(new NewContextOptions().setViewportSize(1920,1080).setRecordVideoDir(Paths.get("C:\\Users\\venkatesh\\Videos\\Playwright recordings")));;
	
		Page page=context.newPage();
		
		page.navigate("https://www.youtube.com/");
		
		page.screenshot(new ScreenshotOptions().setPath(Paths.get("YTHomepage.png")));
				
		page.locator("(//*[@id='endpoint'])[5]").click();
				
		page.goBack();
		
		Thread.sleep(2000);
		
		page.goForward();
		
		Thread.sleep(2000);
		
		page.locator("//span[text()='Clear all watch history']").click();
		
		page.locator("//*[@id=\"confirm-button\"]/yt-button-shape/button/div/span").click();
		
		Locator errormsg=page.locator("//*[@id=\"message\"]");
		
		System.out.println(errormsg);
		
		page.close();

	}
}
