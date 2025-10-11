package selenium1;


public class sele 
{
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Chromedriver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();

        // Open a website
        driver.get("https://www.google.com");

        // Print title of page
        System.out.println("Title: " + driver.getTitle());

        // Close browser
        driver.quit();
	}
}
