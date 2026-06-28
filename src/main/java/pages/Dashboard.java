package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Dashboard {
    WebDriver driver;
    @FindBy(css = "div.bg-white.rounded-2xl.shadow-lg")
    private List<WebElement> galleryCards;

    @FindBy(css = "a[download][class*='bg-blue-500']")
    private List<WebElement> downloadButtons;

    @FindBy(xpath = "//button[contains(text(), 'Update')]")
    private List<WebElement> UpdateButtons;

    @FindBy(xpath = "//button[contains(text(), 'Delete')]")
    private List<WebElement> deleteButtons;


    // Locating all gallery images
    @FindBy(css = "img[data-id]")
    private List<WebElement> galleryThumbnails;

    @FindBy(id = "modalImage")
    private WebElement modalImage;

    @FindBy(xpath = "//button[contains(text(), 'Logout')]")
    private WebElement logoutButton;

    public Dashboard(WebDriver driver){

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean areCardsLoaded() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // This is standard Selenium logic:
            // It waits until the galleryCards list is visible on the screen
            wait.until(ExpectedConditions.visibilityOfAllElements(galleryCards));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areDownloadButtonsVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // This is standard Selenium logic:
            // It waits until the galleryCards list is visible on the screen
            wait.until(ExpectedConditions.visibilityOfAllElements(downloadButtons));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areUpdateButtonsVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // This is standard Selenium logic:
            // It waits until the galleryCards list is visible on the screen
            wait.until(ExpectedConditions.visibilityOfAllElements(UpdateButtons));
            return true;
        } catch (Exception e) {
            return false;
        }
    }


    public boolean areDeleteButtonsVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // This is standard Selenium logic:
            // It waits until the galleryCards list is visible on the screen
            wait.until(ExpectedConditions.visibilityOfAllElements(deleteButtons));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickFirstImage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("img[data-id]")));
        if (!galleryThumbnails.isEmpty()) {
            galleryThumbnails.get(0).click();
        } else {
            throw new RuntimeException("No images found in the gallery!");
        }
    }

    public boolean isModalVisible() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(modalImage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLogout() {
        logoutButton.click();
    }


    public String getHeaderText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("h1"))
        ).getText();
    }
}
