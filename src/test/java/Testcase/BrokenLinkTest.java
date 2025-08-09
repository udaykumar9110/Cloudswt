package Testcase;

import Base.BaseTest;
import org.testng.annotations.Test;
import utilities.LinkChecker;

public class BrokenLinkTest extends BaseTest {

    @Test
    public void validateAllLinksOnHomePage() {
        System.out.println("Checking for broken links on: " + driver.getCurrentUrl());
        LinkChecker.checkBrokenLinks(driver);
    }
}
