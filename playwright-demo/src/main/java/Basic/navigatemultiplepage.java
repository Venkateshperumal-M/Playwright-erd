package Basic;

import TestNG.LaunchingBrowser;

import java.nio.file.Paths;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.microsoft.playwright.Page.ScreenshotOptions;
import com.microsoft.playwright.Page;

public class navigatemultiplepage extends LaunchingBrowser
{
	@BeforeMethod
	public void before()
	{
		browserlaunch();
		page.navigate("https://www.youtube.com/");
	}
	@Test
	public void main()
	{
		//Thread.sleep(3000);
		page.screenshot(new ScreenshotOptions().setPath(Paths.get("yt.jpg")));

		Page page2=context.newPage();
		page2.navigate("https://www.instagram.com/");
		//Thread.sleep(3000);
		page2.screenshot(new ScreenshotOptions().setPath(Paths.get("instagram.jpg")));
	}
	@AfterMethod
	public void after()
	{
		closebrowser();
	}
}
