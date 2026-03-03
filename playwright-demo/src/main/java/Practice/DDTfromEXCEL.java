package Practice;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.ScreenshotOptions;

import Browser.OpencloseBrowser;

public class DDTfromEXCEL 
{
	OpencloseBrowser ocb=new OpencloseBrowser();
	SoftAssert sa=new SoftAssert();
	
	@DataProvider(name = "cred")
	public Object[][] cred() throws IOException
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\venkatesh\\Music\\DDTfromEXCEL.xlsx");
		Workbook wb=new XSSFWorkbook(fis);
		Sheet sh=wb.getSheet("b");
		
		Object[][] data=new Object[1][6];
		
		data[0][0]=sh.getRow(1).getCell(0).toString();//fn
		data[0][1]=sh.getRow(1).getCell(1).toString();//ln
		data[0][2]=sh.getRow(1).getCell(2).toString();//email
		data[0][3]=sh.getRow(1).getCell(3).toString();//mobile
		data[0][4]=sh.getRow(1).getCell(4).toString();//subject
		data[0][5]=sh.getRow(1).getCell(5).toString();//caddress
		
		System.out.println(data.toString());
		return data;
	}
	
	@BeforeMethod
	public void open()
	{
		ocb.open();
		ocb.page.navigate("https://demoqa.com/automation-practice-form");
	}
	
	@Test(dataProvider = "cred")
	public void main(String fn,String ln,String email,String mobile,String sub,String ca) throws InterruptedException
	{
		/*
		 * ocb.page.locator("#firstName").fill(fn);
		 * ocb.page.locator("#lastName").fill(ln);
		 * ocb.page.locator("#userEmail").fill(email);
		 * ocb.page.locator("//label[text()='Male']//..//input[@name='gender']").click()
		 * ; ocb.page.locator("#userNumber").fill(mobile);
		 * ocb.page.locator("//input[@id='dateOfBirthInput']").click();
		 * ocb.page.locator(
		 * "//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div/div/div[2]/div[2]/div[1]/div[4]"
		 * ).click(); ocb.page.locator("#subjectsInput").fill(sub); ocb.page.locator(
		 * "//label[text()='Sports']/..//input[@id='hobbies-checkbox-1']").click();
		 * ocb.page.locator("#uploadPicture").setInputFiles(Paths.get(
		 * "C:\\Users\\venkatesh\\Pictures\\23027.jpg"));
		 * ocb.page.locator("#currentAddress").fill(ca);
		 */
		
		ocb.page.locator("//div[text()='Alerts, Frame & Windows']").click();
		ocb.page.locator("//span[text()='Alerts']").click();
		String ptitle=ocb.page.title();
		
//		sa.assertEquals(ptitle, "demosit");
		sa.assertTrue(ptitle.contains("demosit"));
		
		Locator ab=ocb.page.locator("#alertButton");
		boolean btn=ab.isVisible();
		sa.assertTrue(btn);
		ab.click();
		//ab.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("C:\\Users\\venkatesh\\Pictures\\Screenshots\\alertbutton.png")));
		
		
		Thread.sleep(3000);
		ocb.page.onDialog(dialog -> {dialog.accept();
		System.out.println(dialog.message());});
		
		//ocb.page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("C:\\Users\\venkatesh\\Pictures\\Screenshots\\Fullpage.png")));
		
		sa.assertAll();
	}
	
	public void close()
	{
		ocb.close();
	}
}
