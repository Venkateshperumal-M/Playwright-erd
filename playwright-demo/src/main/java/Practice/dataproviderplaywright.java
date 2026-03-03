package Practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class dataproviderplaywright 
{
	SoftAssert sa=new SoftAssert();
	
	public void main()
	{
		Playwright pw=Playwright.create();
		Browser browser=pw.chromium().launch(new LaunchOptions().setHeadless(false).setSlowMo(1000));
		BrowserContext context=browser.newContext(new NewContextOptions());//.setRecordVideoDir(Paths.get("C:\\Users\\venkatesh\\Videos\\Playwright recordings")));
	
		Page page=context.newPage();
	
		page.navigate("https://www.instagram.com/");
		String title=page.title();
		
		sa.assertEquals(title, "Instagram");
		System.out.println("hi");
		
		sa.assertAll();
	}

}
