package tests;

import Pages.CareersPage;
import Pages.HomePage;
import Pages.LeverPage;
import Pages.QAJobsPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import Pages.*;
import utils.BrowserFactory;
import utils.ScreenshotUtil;

public class InsiderTest {

    WebDriver driver;
    HomePage homePage;
    CareersPage careersPage;
    QAJobsPage qaJobsPage;
    LeverPage leverPage;

    @Parameters("browser")
    @BeforeClass
    public void setup(@Optional("chrome") String browser) {
        driver = BrowserFactory.getDriver(browser);
        driver.manage().window().maximize();
        driver.get("https://useinsider.com/");
    }

    @Test(priority = 1)
    public void verifyHomePage() {
        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isHomePageOpened(), "Home page not opened");
    }

    @Test(priority = 2)
    public void verifyCareerPageBlocks() {
        homePage.navigateToCareers();
        careersPage = new CareersPage(driver);
        Assert.assertTrue(careersPage.areAllBlocksDisplayed(), "Career page sections missing");
    }

    @Test(priority = 3)
    public void verifyQAJobFilters() {
        careersPage.goToQAPage();
        qaJobsPage = new QAJobsPage(driver);
        qaJobsPage.clickSeeAllJobs();
        qaJobsPage.applyFilters();
        Assert.assertTrue(qaJobsPage.isJobListPresent(), "No QA jobs found");
        Assert.assertTrue(qaJobsPage.validateJobs(), "Job data mismatch");
    }

    @Test(priority = 4)
    public void verifyViewRoleRedirect() {
        qaJobsPage.clickViewRole();
        leverPage = new LeverPage(driver);
        Assert.assertTrue(leverPage.isLeverPage(), "Not redirected to Lever page");
    }

    @AfterMethod
    public void captureOnFailure(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            ScreenshotUtil.takeScreenshot(driver, result);
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
