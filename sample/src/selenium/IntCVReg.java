package selenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IntCVReg 
{
	@Test
	 public void openIntcvSite()  throws Exception {
		// Load Excel file
        FileInputStream fis = new FileInputStream("C:\\Users\\venkatesh\\Documents\\IntCvReg.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("a");

        // Read values from Excel
        //String FirstName1 = sh.getRow(0).getCell(1).toString(); // Row 1, Column B
        //String LastName1 = sh.getRow(1).getCell(1).toString();  // Row 2, Column B
        //String Url = sh.getRow(3).getCell(1).toString();       // Row 4, Column B
        
        //firstname
        Row row1=sh.getRow(0);
        Cell cell1=row1.getCell(1);
        String Firstname=cell1.toString();
        
        //lastname
        Row row2=sh.getRow(1);
        Cell cell2=row2.getCell(1);
        String Lastname=cell2.toString();
        
        //url
        Row row3=sh.getRow(2);
        Cell cell3=row3.getCell(1);
        String Url=cell3.toString();
        
        //email address
        Row row4=sh.getRow(3);
        Cell cell4=row4.getCell(1);
        String Email=cell4.toString();
        
        //phone
        Row row5=sh.getRow(4);
        Cell cell5=row5.getCell(1);
        String Phone=cell5.toString();
        
        //aboutmy
        Row row6=sh.getRow(5);
        Cell cell6=row6.getCell(1);
        String Aboutmy=cell6.toString();
        
        //jobtitle
        Row row7=sh.getRow(6);
        Cell cell7=row7.getCell(1);
        String Jobtitle=cell7.toString();
        
        //Certification
        Row row8=sh.getRow(7);
        Cell cell8=row8.getCell(1);
        String Certification=cell8.toString();
        
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

       
        driver.get("https://gnfbots.com/Registration?utm_source=chatgpt.com");
        //driver.findElement(By.xpath("//*[@id=\"input\"]")).sendKeys("https://gnfbots.com/Registration?utm_source=chatgpt.com");
        //driver.findElement(By.xpath("//*[@id=\"srchfrm\"]/div/fluent-button//button")).click();
        Thread.sleep(2000); // Optional: use WebDriverWait instead

        driver.findElement(By.xpath("//*[@id=\"divCaptcha\"]/div/div[1]/div[1]/label/span")).click();
        driver.findElement(By.id("btnStartReg")).click();
        Thread.sleep(2000);

        //firstname
        driver.findElement(By.id("txtFirstName")).sendKeys(Firstname);
        //lastname
        driver.findElement(By.id("txtLastName")).sendKeys(Lastname);
        //email
        driver.findElement(By.id("txtEmail")).sendKeys(Email);
        //phone
        driver.findElement(By.xpath("//*[@id=\"four-panel\"]/div[2]/div/div[4]/div[1]/div/div")).click();
        driver.findElement(By.xpath("//*[@id=\"iti-0__item-kz\"]/span[1]")).click();
        driver.findElement(By.id("phone")).sendKeys(Phone);
        //aboutmyself
        driver.findElement(By.id("txtAboutme")).sendKeys(Aboutmy);
        //jobtitle
        driver.findElement(By.id("txtctjbrl")).sendKeys(Jobtitle);
        //certification
        driver.findElement(By.id("txtcert")).sendKeys(Certification +Keys.ENTER);
        //visa screen status
        driver.findElement(By.xpath("//select[@id='ddlvisa']/../..//*[@id=\"ddlvisa\"]/option[2]")).click();
        //english language exam status
        driver.findElement(By.xpath("//select[@id='ddlPassedExam']/../../..//*[@id=\"ddlPassedExam\"]/option[8]")).click();
        //language
        driver.findElement(By.xpath("//select[@id='txtlanguage']/..//*[@id=\"txtlanguage\"]/option[6]")).click();
        //proficiency
        driver.findElement(By.xpath("//select[@id='proficiencySelect']/..//*[@id=\"proficiencySelect\"]/option[3]")).click();
        //add another
        //driver.findElement(By.id("languageaddanother")).click();
        //language-1
        //driver.findElement(By.)
        //role
        driver.findElement(By.xpath("//select[@id='roleSelect']/..//*[@id=\"roleSelect\"]/option[2]")).click();
        //have you passed nclex exam
        driver.findElement(By.xpath("//*[@id=\"nclexdiv\"]/div/div[1]/label/..//*[@id=\"rdNclex-rnY\"]")).click();
        //nclex state
        driver.findElement(By.xpath("//select[@id='txtNclexState']/..//*[@id=\"txtNclexState\"]/option[14]")).click();
        //ncsbn id
        driver.findElement(By.id("txtNclexlicense")).sendKeys("01102025");
        //issue date
        driver.findElement(By.xpath("//*[@id=\"issuedate\"]/input")).click();
        driver.findElement(By.xpath("/html/body/div[7]/div[1]/table/thead/tr[2]/th[1]")).click();
        driver.findElement(By.xpath("/html/body/div[7]/div[1]/table/tbody/tr[4]/td[5]")).click(); //25 date
        //skills
        driver.findElement(By.xpath("//*[@id=\"dropdownMenuButton\"]")).click();
        driver.findElement(By.xpath("//label[text()=' Adult Medical Cardiovascular Unit']/..//input[@class='checkbox checkbox-skill']")).click();
        driver.findElement(By.xpath("//label[text()=' Cardiovascular operating System']/..//input[@class='checkbox checkbox-skill']")).click();
        driver.findElement(By.xpath("//label[text()=' HIPAA and regulatory compliance']/..//input[@class='checkbox checkbox-skill']")).click();
        driver.findElement(By.xpath("//label[text()=' Patient education and discharge planning']/..//input[@class='checkbox checkbox-skill']")).click();
        driver.findElement(By.xpath("//label[text()=' Vital signs monitoring and interpretation']/..//input[@class='checkbox checkbox-skill']")).click();
        //next button
        driver.findElement(By.xpath("//*[@id=\"four-panel\"]/div[3]/a")).click();
        
        //2nd page
        
        //start date
        driver.findElement(By.xpath("//*[@id=\"txtfromyear\"]/input")).click();
        driver.findElement(By.xpath("/html/body/div[7]/div[2]/table/tbody/tr/td/span[7]")).click();
        //end date
        driver.findElement(By.xpath("//*[@id=\"txttoyear\"]/input")).click();
        driver.findElement(By.xpath("/html/body/div[7]/div[2]/table/tbody/tr/td/span[10]")).click();
        
        driver.quit();
		
	}
}
