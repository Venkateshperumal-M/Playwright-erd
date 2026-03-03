package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;


public class Youtube extends LaunchingBrowser
{
	@BeforeMethod
	public void browserlaunch1()
	{
		browserlaunch();
		page.navigate("https://www.youtube.com/");
	}
	@Test
	public void main()
	{
		Locator search=page.locator("input[name='search_query']");
		search.fill("tamilsongs");
		Locator searchbox=page.locator("//*[@id=\"center\"]/yt-searchbox/button");
		searchbox.click();
	}
	@AfterMethod
	public void after()
	{
		closebrowser();
	}
}
