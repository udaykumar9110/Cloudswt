package utilities;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LinkChecker {

    public static void checkBrokenLinks(WebDriver driver) {
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + allLinks.size());

        int brokenCount = 0;

        for (WebElement link : allLinks) {
            String url = link.getAttribute("href");

            // Skip if href is null or empty
            if (url == null || url.isEmpty()) {
                continue;
            }

            try {
                HttpURLConnection connection = (HttpURLConnection) (new URL(url).openConnection());
                connection.setRequestMethod("HEAD");
                connection.connect();
                int responseCode = connection.getResponseCode();

                if (responseCode >= 400) {
                    System.out.println("❌ Broken Link: " + url + " --> " + responseCode);
                    brokenCount++;
                } else {
                    System.out.println("✅ Valid Link: " + url + " --> " + responseCode);
                }
            } catch (Exception e) {
                System.out.println("⚠️ Error checking link: " + url + " --> " + e.getMessage());
            }
        }

        System.out.println("🔎 Total Broken Links: " + brokenCount);
    }
}
