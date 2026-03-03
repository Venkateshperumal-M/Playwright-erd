package Basic;

import TestNG.LaunchingBrowser;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Flipkart extends LaunchingBrowser
{
	@BeforeMethod
	public void before()
	{
		browserlaunch();
		page.navigate("https://www.flipkart.com/");
	}	
	
	@Test	
	public void main()
	{
		page.locator("//span[text()='Login']").hover();
		page.locator("//span[text()='Sign Up']").click();
		//men page
		page.locator("//span[text()='Men']").click();
		//t-shirt
		page.locator("//a[text()='T-Shirts']").click();
		//1st t-shirt
		page.locator("//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[2]/div/div[1]/div/a/div[1]/div/div/div/img").click();
		page.waitForLoadState();
		//add to cart
		page.locator("//*[@id=\"swatch-1-size\"]/a").click();
	}
	
	@AfterMethod
	public void after()
	{
		closebrowser();
	}
}
