package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;

public class Instagram extends LaunchingBrowser
{
	@BeforeMethod
	public void browserlaunch1()
	{
		browserlaunch();
		page.navigate("https://www.instagram.com/");
	}
	@Test
	public void main()
	{
		Locator username=page.locator("//input[@name='username']");
		username.fill("test@wi.c");
		Locator password=page.locator("input[name='password']");
		password.fill("1234");
	}
	@AfterMethod
	public void after()
	{
		closebrowser();
	}
}
