package GalleryTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Dashboard;
import pages.HomePage;

import java.time.Duration;

import static org.testng.Assert.assertEquals;
import static org.testng.AssertJUnit.assertTrue;

public class SecurityTests extends BaseTest{

    @Test(groups = {"security"})

    public void testLogoutFlow() {
        // 1. Log in to get to the dashboard
        HomePage homePage = new HomePage(driver);
        Dashboard dashboard = homePage.clickLogin()
                .login("test","test123");

        // 2. Perform logout
        dashboard.clickLogout();

        // 3. Verify we are back on the home page (or login page)



        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

// Wait until the URL contains the expected part
        wait.until(ExpectedConditions.urlToBe("https://gallery.ghost-stories.org/"));
        String actualUrl = driver.getCurrentUrl();

        assertEquals(actualUrl, "https://gallery.ghost-stories.org/",
                "Logout failed: URL did not match the expected home page URL.");
    }

    @Test(groups = {"security"})
    public void testUnauthorizedLogin(){
        HomePage home = new HomePage(driver);
        home.clickLogin().login("test","test111");
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
        By errorLocator = By.cssSelector(".text-red-600.mb-4.font-semibold.text-center");
        wait.until(ExpectedConditions.visibilityOfElementLocated(errorLocator));
        String errorMessage = driver.findElement(errorLocator).getText();
        Assert.assertEquals(errorMessage,"Invalid username or password.");
    }

    @Test(groups = {"security"})
    public void testProtectedRoute(){
        HomePage home = new HomePage(driver);
        driver.get("https://gallery.ghost-stories.org/gallery");
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
        By locator = By.cssSelector("h1");
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        String errorMessage = driver.findElement(locator).getText();
        Assert.assertTrue(errorMessage.contains("Page not found"),"Incorrect error message");
    }
}




