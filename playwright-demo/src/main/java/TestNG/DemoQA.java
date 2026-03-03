 package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DemoQA extends LaunchingBrowser
{
	@DataProvider(name="textbox")
	public Object[][] logindata()
	{
		long fullname=System.currentTimeMillis();
		return new Object[][]
		{
			{fullname+"fullname1","email1","currentaddress1","permanentaddress1"},
			{"fullname2","email2","currentaddress2","permanentaddress2"}
		};
	}
	
	@BeforeMethod
	public void login()
	{
		browserlaunch();
		page.navigate("https://demoqa.com/text-box");
	}
	
	@Test(dataProvider = "textbox")
	public void filling(String fullname,String email,String caddress,String paddress)
	{
		page.locator("#userName").fill(fullname);
		page.locator("#userEmail").fill(email);
		page.locator("#currentAddress").fill(caddress);
		page.locator("#permanentAddress").fill(paddress);
		
		page.locator("//span[text()='Check Box']	").click();
	}
	
	@AfterMethod
	public void close()
	{
		closebrowser();
	}
}
//https://demoqa.com/text-box