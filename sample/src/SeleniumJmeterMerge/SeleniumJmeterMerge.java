package SeleniumJmeterMerge;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumJmeterMerge 
{
	public static void main(String[] args) throws Exception 
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://gnfbots.com/Registration?utm_source=chatgpt.com");
		
		System.out.println("Selenium executed");
		driver.quit();
		
		String jmeterpath="C:\\Users\\venkatesh\\Downloads\\jmeter\\apache-jmeter-5.6.3\\apache-jmeter-5.6.3\\bin\\jmeter.bat";
		String jmxfilepath="C:\\Users\\venkatesh\\Documents\\jmeter\\apache-jmeter-5.6.3\\apache-jmeter-5.6.3\\bin\\intCVloginpage.jmx";
		
		ProcessBuilder pb=new ProcessBuilder(jmeterpath, "-n", "-t", jmxfilepath, "-l", "result.jtl");
		pb.inheritIO();
		
		Process pro=pb.start();
		pro.waitFor();
		
		System.out.println("Jmeter test executed");
	}
}
