package Basic;

import TestNG.LaunchingBrowser;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;

public class Demo_QA_Copy_Paste extends LaunchingBrowser
{
	@BeforeMethod
	public void before()
	{
		browserlaunch();
		page.navigate("https://demoqa.com/text-box");
		System.out.println(page.url());
		
	}	
		
	@Test
	public void main()
	{
		String fills="User "+System.currentTimeMillis();
		Locator fullname=page.locator("#userName");
		fullname.fill(fills);
		fullname.click();
		page.keyboard().press("Control+A");
		page.keyboard().press("Control+C");
		Locator gmail=page.locator("#userEmail");
		gmail.click();
		page.keyboard().press("Control+V");
		fullname.fill("Venkatesh1");
		fullname.click();
		page.keyboard().press("Control+A");
		page.keyboard().press("Control+C");
		Locator caddress=page.locator("#currentAddress");
		caddress.click();
		page.keyboard().press("Control+V");
		
		
	}
	
	@AfterMethod
	public void after()
	{
		closebrowser();
	}
}
