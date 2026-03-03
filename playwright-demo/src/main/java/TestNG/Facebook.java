package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;

public class Facebook extends LaunchingBrowser {

    @BeforeMethod
    public void launch() {
        browserlaunch();
        page.navigate("https://www.facebook.com/");
    }

    @DataProvider(name = "userData")
    public Object[][] userData() {
        return new Object[][] {
            {"test1@mi.co", "12345"},
            {"test2@mi.co", "abcd123"},
            {"test3@mi.co", "pass123"},
            {"test4@mi.co", "test4"}
        };
    }

    @Test(dataProvider = "userData")
    public void main(String emailData, String passwordData) {
        Locator email = page.locator("input[name='email']");
        email.fill(emailData);

        Locator password = page.locator("input[name='pass']");
        password.fill(passwordData);
    }

    @AfterMethod
    public void close() {
        closebrowser();
    }
}
