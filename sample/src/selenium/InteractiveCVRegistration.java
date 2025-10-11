package selenium;


import java.time.Duration;

import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;

import org.openqa.selenium.Keys;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class InteractiveCVRegistration 
{
	//public void openIntcvSite()  throws InterruptedException 
	public static void main(String[] args) throws Exception
	{
			WebDriverManager.chromedriver().setup();
		 
	        WebDriver driver = new ChromeDriver();	
	        
	        driver.manage().window().maximize();
	        
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	        
	        
	        //driver.get("https://gnfbots.com/Registration?utm_source=chatgpt.com");
	        
	        System.out.println(driver.getTitle());
	        
	        Thread.sleep(2000);
	        
	        
	        //im not robot
	        driver.findElement(By.xpath("//*[@id=\"divCaptcha\"]/div/div[1]/div[1]/label/span")).click();
	        
	        driver.findElement(By.xpath("//*[@id=\"btnStartReg\"]")).click();
	        
	        
	        //1st page
	        //fn
	        driver.findElement(By.id("txtFirstName")).sendKeys("venkattt");
	        
	        //ln
	        driver.findElement(By.id("txtLastName")).sendKeys("esh");
	        
	        //email
	        driver.findElement(By.id("txtEmail")).sendKeys("venkat@u.co");
	        
	        //phone num
	        driver.findElement(By.name("phone")).sendKeys("3647589");
	        
	        //about myself
	        driver.findElement(By.id("txtAboutme")).sendKeys("WebDriverManager cannot be resolved WebDriver cannot be reso cannot be resolved WebDriver cannot be resolved to a type ChromeDriver cannot be resolved to a typeWebDriverManager cannot be resolved WebDriver cannot be resolved to a type ChromeDriver cannot be resolved to a type");
	        
	        //job title 
	        driver.findElement(By.id("txtctjbrl")).sendKeys("jobtitle");
	        
	        //certification
	        driver.findElement(By.id("txtcert")).sendKeys("certificationfield"+Keys.ENTER);
	        
	        driver.findElement(By.id("txtcert")).sendKeys("certificate"+Keys.ENTER);
	        
	        driver.findElement(By.id("txtcert")).sendKeys("notapplicable"+Keys.ENTER);
	        
	        driver.findElement(By.id("txtcert")).sendKeys("resources"+Keys.ENTER);
	        
	        //driver.findElement(By.id("txtcert")).sendKeys("webdrivermanager"+Keys.ENTER);
	        

	        //visa screen status
	        driver.findElement(By.xpath("//select[@id='ddlvisa']/../..//option[text()='Yes']")).click();
	        
	        
	        //english language exam status
	        driver.findElement(By.xpath("//select[@id='ddlPassedExam']/../..//option[text()='Not Applicable']")).click();
	        
	        
	        //language
	        driver.findElement(By.xpath("//select[@id='txtlanguage']/../..//option[text()='Tamil']")).click();
	        
	        
	        //proficiency
	        driver.findElement(By.xpath("//select[@id='proficiencySelect']/../..//option[text()='Expert']")).click();
	        
	        
	        //role
	        driver.findElement(By.xpath("//select[@id='roleSelect']/../..//option[text()='Nurse']")).click();
	        
	        
	        //have you passed nclex exam
	        driver.findElement(By.xpath("//*[@id=\"nclexdiv\"]/div/div[1]/label/..//input[@name='NCLEXRN']")).click();
	        
	        
	        //nclex state
	        driver.findElement(By.xpath("//select[@id='txtNclexState']/../../..//option[text()='Nebraska']")).click();
	        
	        
	        //issue date
	        driver.findElement(By.xpath("//*[@id=\"issuedate\"]/input")).click();
	        
	        
	        //calender
	        driver.findElement(By.xpath("/html/body/div[7]/div[1]/table/thead/tr[2]/th[1]")).click();
	        
	        driver.findElement(By.xpath("/html/body/div[7]/div[1]/table/tbody/tr[5]/td[2]")).click();
	        
	        
	        //ncsbn id
	        driver.findElement(By.id("txtNclexlicense")).sendKeys("29092025");
	        
	        
	        //skills
	        driver.findElement(By.xpath("//button[@id='dropdownMenuButton']")).click();
	        
	        driver.findElement(By.xpath("//*[@id=\"four-panel\"]/div[2]/div/div[6]/div[1]/div/ul/li[3]/label/..//input[@type='checkbox']")).click();
	        
	        driver.findElement(By.xpath("//*[@id=\"four-panel\"]/div[2]/div/div[6]/div[1]/div/ul/li[23]/label/..//input[@type='checkbox']")).click();
	        
	        driver.findElement(By.xpath("//*[@id=\"four-panel\"]/div[2]/div/div[6]/div[1]/div/ul/li[27]/label/..//input[@type='checkbox']")).click();
	        
	        Thread.sleep(2000);
	        
	        driver.findElement(By.xpath("//*[@id=\"four-panel\"]/div[3]/a")).click();
	        
	        
	        //2nd page
	        //start date
	        driver.findElement(By.id("txtfromyear")).click();
	        
	        driver.findElement(By.xpath("//span[text()='Mar']")).click();
	        
	        
	        //end date
	        driver.findElement(By.xpath("//*[@id=\"txttoyear\"]/input")).click();
	        
	        driver.findElement(By.xpath("//span[text()='Oct']")).click();
	        
	        
	        //job title
	        driver.findElement(By.id("txtjobrole")).sendKeys("Automated testing");
	        
	        
	        //facility name
	        driver.findElement(By.id("txtfacilityname")).sendKeys("web applications,");
	        
	        
	        //facility location
	        driver.findElement(By.id("txtfacilitylocation")).sendKeys("interacts with browsers directly.");
	        
	        
	        //job summary
	        driver.findElement(By.id("doc")).sendKeys("Selenium is an open-source framework primarily used for automating web browsers. It allows you to write scripts that simulate user actions on web pages like clicking buttons, entering text, navigating between pages, and more.Selenium is an open-source framework primarily used for automating web browsers. It allows you to write scripts that simulate user actions on web pages like clicking buttons, entering text, navigating between pages, and more.");
	        
	        
	        //addanother
	        driver.findElement(By.xpath("//*[@id=\"epaddanother\"]")).click();
	        
	        
	        //start date
	        driver.findElement(By.xpath("(//*[@id=\"txtfromyear\"]/input)[2]")).click();
	        
	        driver.findElement(By.xpath("/html/body/div[7]/div[2]/table/tbody/tr/td/span[7]")).click();
	        
	        
	        //end date
	        driver.findElement(By.xpath("(//*[@id=\"txttoyear\"]/input)[2]")).click();
	        
	        driver.findElement(By.xpath("/html/body/div[7]/div[2]/table/tbody/tr/td/span[11]")).click();
	        
	        
	        //job title
	        driver.findElement(By.xpath("(//input[@id='txtjobrole'])[2]")).sendKeys("Regression testing,");
	        
	        
	        //facility name
	        driver.findElement(By.xpath("(//*[@id=\"txtfacilityname\"])[2]")).sendKeys("integration pipelines.");
	        
	        
	        //facility location
	        driver.findElement(By.xpath("(//*[@id=\"txtfacilitylocation\"])[2]")).sendKeys("interacts with browsers directly.");
	        
	        System.out.println(driver.getCurrentUrl().toString());
	        
	        
	        //job summary
	        //bold
	        driver.findElement(By.xpath("//*[@id=\"five-panel\"]/div[2]/div[2]/div/div[8]/div[1]/button[1]")).click();
	        
	        
	        //italic
	        driver.findElement(By.xpath("//*[@id=\"five-panel\"]/div[2]/div[2]/div/div[8]/div[1]/button[2]")).click();
	     
	        driver.findElement(By.xpath("(//*[@id=\"doc\"])[2]")).sendKeys("Purpose: Automated testing of web applications, but also used for web scraping, browser automation, and repetitive web tasks.Components:Selenium WebDriver: Core tool that interacts with browsers directly.Selenium IDE: A browser plugin for recording and playback of ");
	        
	        Thread.sleep(2000);
	        
	        driver.findElement(By.xpath("//*[@id=\"five-panel\"]/div[3]/div[2]/a")).click();
	        
	        
	        //3rd page
	        //degree
	        driver.findElement(By.id("ddldegree")).click();
	        
	        driver.findElement(By.xpath("//*[@id=\"ddldegree\"]/option[2]")).click();
	        
	        
	        //university
	        driver.findElement(By.id("txtuniversity")).sendKeys("MS University");
	        
	        
	        //from year
	        driver.findElement(By.xpath("//*[@id=\"txtedufromyear\"]/input")).click();
	        
	        driver.findElement(By.xpath("/html/body/div[7]/div[2]/table/tbody/tr/td/span[1]")).click();
	        
	        
	        //to year
	        driver.findElement(By.xpath("//*[@id=\"txtedutoyear\"]/input")).click();
	        
	        driver.findElement(By.xpath("/html/body/div[7]/div[2]/table/tbody/tr/td/span[5]")).click();
	        
	        
	        //add another
	        driver.findElement(By.id("eduaddanother")).click();
	        
	        
	        //degree-2
	        driver.findElement(By.xpath("(//*[@id=\"ddldegree\"])[2]")).click();
	        
	        driver.findElement(By.xpath("(//*[@id=\"ddldegree\"]/option[3])[2]")).click();
	        
	        
	        //university-2
	        driver.findElement(By.xpath("(//input[@id='txtuniversity'])[2]")).sendKeys("Anna univ");
	        
	        
	        //from year-2
	        driver.findElement(By.xpath("(//*[@id=\"txtedufromyear\"]/input)[2]")).click();
	        
	        driver.findElement(By.xpath("(/html/body/div[7]/div[2]/table/tbody/tr/td/span[2])[1]")).click();
	        
	        
	        //to year-2
	        driver.findElement(By.xpath("(//*[@id=\"txtedutoyear\"]/input)[2]")).click();
	        
	        driver.findElement(By.xpath("(/html/body/div[7]/div[2]/table/tbody/tr/td/span[9])[1]")).click();
	        
	        
	        //image upload
	        driver.findElement(By.id("imageFile")).sendKeys("C:\\Users\\venkatesh\\Pictures\\google-anime-ilrdu68no4bk9agc.jpg");
	        
	        
	        //video upload
	        driver.findElement(By.xpath("//*[@id=\"videoFile\"]")).sendKeys("C:\\Users\\venkatesh\\Videos\\Screen Recordings\\Recording 2025-08-29 153105.mp4");
	        
	        
	        //add another-2
	        driver.findElement(By.id("eduaddanother")).click();
	        
	        
	        //degree-3
	        driver.findElement(By.xpath("(//*[@id=\"ddldegree\"])[3]")).click();
	        
	        driver.findElement(By.xpath("(//*[@id=\"ddldegree\"]/option[5])[3]")).click();
	        
	        
	        //university-3
	        driver.findElement(By.xpath("(//*[@id=\"txtuniversity\"])[3]")).sendKeys("anna uni");
	        
	        
	        //from year-3
	        driver.findElement(By.xpath("(//*[@id=\"txtedufromyear\"]/input)[3]")).click();
	        
	        driver.findElement(By.xpath("/html/body/div[7]/div[2]/table/tbody/tr/td/span[7]")).click();
	        
	        
	        //to year-3
	        driver.findElement(By.xpath("(//*[@id=\"txtedutoyear\"]/input)[3]")).click();
	        
	        driver.findElement(By.xpath("/html/body/div[7]/div[2]/table/tbody/tr/td/span[10]")).click();
	        
	        
	        //submit
	        //driver.findElement(By.xpath("//*[@id=\"six-panel\"]/div[3]/div[2]/a")).click();
	        
	        Thread.sleep(2000);
	        
	        
	        driver.quit();
	}
}
