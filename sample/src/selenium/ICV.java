package selenium;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ICV {

    private WebDriver driver;
    private String baseUrl;

    public void setUp() {
        // Automatically setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*"); // Add this if needed for your app

        driver = new ChromeDriver(options);
        baseUrl = "https://www.blazedemo.com/";
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
    }

    public void test() {
        driver.get("https://gnfbots.com/Registration?utm_source=chatgpt.com");

        driver.findElement(By.cssSelector("span.checkmark > span")).click();
        driver.findElement(By.id("btnStartReg")).click();

        driver.findElement(By.id("txtFirstName")).clear();
        driver.findElement(By.id("txtFirstName")).sendKeys("venkat");

        driver.findElement(By.id("txtLastName")).clear();
        driver.findElement(By.id("txtLastName")).sendKeys("venkatesh");

        driver.findElement(By.id("txtEmail")).clear();
        driver.findElement(By.id("txtEmail")).sendKeys("venkat@g.co");

        driver.findElement(By.id("phone")).clear();
        driver.findElement(By.id("phone")).sendKeys("12333444");

        driver.findElement(By.id("txtAboutme")).clear();
        driver.findElement(By.id("txtAboutme")).sendKeys("Please share a brief personal summary that highlights your background, career journey, and future ambitions. Please share a brief personal summary that highlights your background, career journey, and future ambitions. Please share a brief personal summary that highlights your background, career journey, and future ambitions.");

        driver.findElement(By.id("dropdownMenuButton")).click();

        driver.findElement(By.cssSelector("input.checkbox.checkbox-skill")).click();
        driver.findElement(By.cssSelector("li:nth-of-type(3) .checkbox")).click();
        driver.findElement(By.cssSelector("li:nth-of-type(5) .checkbox")).click();
        driver.findElement(By.cssSelector("li:nth-of-type(15) .checkbox")).click();
        driver.findElement(By.cssSelector("li:nth-of-type(18) .checkbox")).click();
        driver.findElement(By.cssSelector("li:nth-of-type(22) .checkbox")).click();

        driver.findElement(By.cssSelector("#four-panel .row > div:nth-of-type(5)")).click();

        driver.findElement(By.id("txtctjbrl")).clear();
        driver.findElement(By.id("txtctjbrl")).sendKeys("Please share a brief personal summary that highlig");

        driver.findElement(By.id("txtcert")).clear();
        driver.findElement(By.id("txtcert")).sendKeys("vafda");
        driver.findElement(By.cssSelector("#btnAddCert > i.bi.bi-plus-lg")).click();

        driver.findElement(By.id("txtcert")).clear();
        driver.findElement(By.id("txtcert")).sendKeys("fade");
        driver.findElement(By.cssSelector("#btnAddCert > i.bi.bi-plus-lg")).click();

        driver.findElement(By.id("txtcert")).clear();
        driver.findElement(By.id("txtcert")).sendKeys("afaere");
        driver.findElement(By.cssSelector("#btnAddCert > i.bi.bi-plus-lg")).click();

        driver.findElement(By.id("txtcert")).clear();
        driver.findElement(By.id("txtcert")).sendKeys("gsfg");
        driver.findElement(By.cssSelector("#btnAddCert > i.bi.bi-plus-lg")).click();

        driver.findElement(By.id("txtcert")).clear();
        driver.findElement(By.id("txtcert")).sendKeys("afdew");
        driver.findElement(By.cssSelector("#btnAddCert > i.bi.bi-plus-lg")).click();

        driver.findElement(By.id("txtcert")).clear();
        driver.findElement(By.id("txtcert")).sendKeys("eafgag");
        driver.findElement(By.cssSelector("#btnAddCert > i.bi.bi-plus-lg")).click();

        // Dropdown selections
        new Select(driver.findElement(By.id("ddlvisa"))).selectByVisibleText("Yes");
        new Select(driver.findElement(By.id("ddlPassedExam"))).selectByVisibleText("Exempt");
        new Select(driver.findElement(By.id("txtlanguage"))).selectByVisibleText("Urdu");
        new Select(driver.findElement(By.id("proficiencySelect"))).selectByVisibleText("Beginner");
        new Select(driver.findElement(By.id("roleSelect"))).selectByVisibleText("Student");

        driver.findElement(By.linkText("Next")).click();

        // ... continue with rest of your test steps similarly ...
        
        driver.findElement(By.cssSelector("input.form-control.epdate.epfy")).click();
        driver.findElement(By.cssSelector("div:nth-of-type(2) > .table-condensed span:nth-of-type(2)")).click();
        driver.findElement(By.cssSelector("input.form-control.epdate.epty")).click();
        driver.findElement(By.cssSelector("div:nth-of-type(2) span:nth-of-type(6)")).click();

        driver.findElement(By.id("txtjobrole")).clear();
        driver.findElement(By.id("txtjobrole")).sendKeys("fsaa");

        driver.findElement(By.id("txtfacilitylocation")).clear();
        driver.findElement(By.id("txtfacilitylocation")).sendKeys("afdfa");

        driver.findElement(By.id("txtfacilityname")).clear();
        driver.findElement(By.id("txtfacilityname")).sendKeys("fadeedf");

        driver.findElement(By.id("doc")).click();

        driver.findElement(By.cssSelector("#five-panel div:nth-of-type(6)")).click();

        driver.findElement(By.linkText("Next")).click();

        new Select(driver.findElement(By.id("ddldegree"))).selectByVisibleText("Associate");

        driver.findElement(By.id("txtuniversity")).clear();
        driver.findElement(By.id("txtuniversity")).sendKeys("dfadfdfasf");

        driver.findElement(By.cssSelector("input.form-control.edudate.edufromyear")).click();
        driver.findElement(By.cssSelector("div:nth-of-type(2) span:nth-of-type(5)")).click();

        driver.findElement(By.cssSelector("input.form-control.edudate.edutoyear")).click();
        driver.findElement(By.cssSelector("div:nth-of-type(2) span:nth-of-type(9)")).click();

        driver.findElement(By.id("imageFile")).sendKeys("C:\\fakepath\\itachi.jpg");
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public static void main(String[] args) {
        ICV testClass = new ICV();
        try {
            testClass.setUp();
            testClass.test();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            testClass.tearDown();
        }
    }
}
