package GalleryTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Dashboard;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test(groups = {"security","ui"})
            public void loginTest()
           {
               HomePage page = new HomePage(driver);
             LoginPage loginPage = page.clickLogin();
             Dashboard dashboard = loginPage.login("test","test123");
             Assert.assertEquals(dashboard.getHeaderText(),"\uD83C\uDFA8 My Gallery");
           }



}
