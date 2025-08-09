
package Testcase;
import Base.BaseTest;
import com.aventstack.extentreports.*;
import org.testng.annotations.*;
import pages.Homepage;
import pages.LeadershipPage;
import utilities.ExtentManager;
import utilities.ScreenshotUtil;

public class LeadershipTest extends BaseTest {

    ExtentReports extent;
    ExtentTest test;

    @BeforeClass
    public void startReport() {
        extent = ExtentManager.getReportInstance();
        test = extent.createTest("Leadership Bio Click Test");
    }

    @Test
    public void testTomCruiseBioClick20Times() {
        Homepage homepage = new Homepage(driver);
        homepage.Leadership();

        LeadershipPage leadershipPage = new LeadershipPage(driver);

        for (int i = 1; i <= 20; i++) {
            try {
                leadershipPage.clickBioAndClose();
                test.log(Status.PASS, "Iteration " + i + ": Clicked and closed bio successfully.");
                
            } catch (Exception e) {
                String screenshotPath = ScreenshotUtil.captureScreenshot(driver, "Iteration_" + i);
                test.log(Status.FAIL, "Iteration " + i + ": Failed - " + e.getMessage())
                    .addScreenCaptureFromPath(screenshotPath);
            }
        }
    }

    @AfterClass
    public void flushReport() {
        extent.flush();
    }
}
