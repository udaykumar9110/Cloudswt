package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LeadershipPage {
    WebDriver driver;
    WebDriverWait wait;

    public LeadershipPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Explicit wait
    }

    
    By tomCruiseReadBio = By.xpath("//a[@aria-label='Read biography of Tom Krause - Opens link in a new window']");
    By closeButton = By.xpath("//span[@class='ico-ctx-close']");

    // Actions
    public void clickTomCruiseBio() {
        wait.until(ExpectedConditions.elementToBeClickable(tomCruiseReadBio)).click();
    }
    
    public void clickClose() {
        wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();
    }

   
    public void clickBioAndClose() {
        clickTomCruiseBio();
        clickClose();
    }
}
