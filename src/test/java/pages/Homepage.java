
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage {
	WebDriver driver;


	public Homepage(WebDriver driver) {
		this.driver = driver;
	}

	// Locators
	By Leadership = By.xpath("(//a[@class='navItem']/span)[1]");
	By news = By.xpath("(//a[@class='navItem']/span)[2]");
	

	public void Leadership() {
		driver.findElement(Leadership).click();
		
	}


}

