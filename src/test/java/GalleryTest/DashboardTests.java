package GalleryTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Dashboard;
import pages.HomePage;

public class DashboardTests extends BaseTest {
    @Test(groups = {"ui"})
    public void testCardLoaded() {
        // 1. You start at the home page
        HomePage home = new HomePage(driver);

        // 2. You chain the login method directly.
        // Because login() returns a Dashboard object, you get it instantly.
        Dashboard dashboard = home.clickLogin().login("test","test123");

        // 3. Now you perform your dashboard-specific UI checks
        Assert.assertEquals(dashboard.getHeaderText(), "🎨 My Gallery");
        boolean cardsLoaded = dashboard.areCardsLoaded();
        Assert.assertTrue(cardsLoaded, "The gallery cards failed to load on the dashboard.");



    }
    @Test(groups = {"ui"})
    public void testDownloadButtonIsVisible() {
        HomePage home = new HomePage(driver);

        // 2. You chain the login method directly.
        // Because login() returns a Dashboard object, you get it instantly.
        Dashboard dashboard = home.clickLogin().login("test","test123");

        // 3. Now you perform your dashboard-specific UI checks
        Assert.assertEquals(dashboard.getHeaderText(), "🎨 My Gallery");

        Assert.assertTrue(dashboard.areDownloadButtonsVisible(),"Download buttons aren't visible");
    }

    @Test(groups = {"ui"})
    public void testUpdateButtonIsVisible() {
        HomePage home = new HomePage(driver);

        // 2. You chain the login method directly.
        // Because login() returns a Dashboard object, you get it instantly.
        Dashboard dashboard = home.clickLogin().login("test","test123");

        // 3. Now you perform your dashboard-specific UI checks
        Assert.assertEquals(dashboard.getHeaderText(), "🎨 My Gallery");

        Assert.assertTrue(dashboard.areUpdateButtonsVisible(),"Update buttons aren't visible");
    }

    @Test(groups = {"ui"})
    public void testDeleteButtonIsVisible() {
        HomePage home = new HomePage(driver);

        // 2. You chain the login method directly.
        // Because login() returns a Dashboard object, you get it instantly.
        Dashboard dashboard = home.clickLogin().login("test","test123");

        // 3. Now you perform your dashboard-specific UI checks
        Assert.assertEquals(dashboard.getHeaderText(), "🎨 My Gallery");

        Assert.assertTrue(dashboard.areDeleteButtonsVisible(),"Delete buttons aren't visible");
    }

    @Test(groups = {"ui"})
    public void testModalIsVisible() {
        HomePage home = new HomePage(driver);

        // 2. You chain the login method directly.
        // Because login() returns a Dashboard object, you get it instantly.
        Dashboard dashboard = home.clickLogin().login("test","test123");

        // 3. Now you perform your dashboard-specific UI checks
        Assert.assertEquals(dashboard.getHeaderText(), "🎨 My Gallery");
        dashboard.clickFirstImage();
        Assert.assertTrue(dashboard.isModalVisible(),"Modal isn't visible");
    }


}