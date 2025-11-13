package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class QAJobsPage extends BasePage {

    By seeAllJobsBtn = By.xpath("//a[contains(text(),'See all QA jobs')]");
    By locationFilter = By.id("select2-filter-by-location-container");
    By departmentFilter = By.id("select2-filter-by-department-container");
    By jobsList = By.cssSelector("div.position-list-item");
    By viewRoleBtn = By.xpath("//a[contains(text(),'View Role')]");

    public QAJobsPage(WebDriver driver) {
        super(driver);
    }

    public void clickSeeAllJobs() {
        driver.findElement(seeAllJobsBtn).click();
    }

    public void applyFilters() {
        driver.findElement(locationFilter).click();
        driver.findElement(By.xpath("//li[contains(text(),'Istanbul, Turkey')]")).click();
        driver.findElement(departmentFilter).click();
        driver.findElement(By.xpath("//li[contains(text(),'Quality Assurance')]")).click();
    }

    public boolean isJobListPresent() {
        List<WebElement> jobs = driver.findElements(jobsList);
        return jobs.size() > 0;
    }

    public boolean validateJobs() {
        List<WebElement> jobs = driver.findElements(jobsList);
        for (WebElement job : jobs) {
            String text = job.getText();
            if (!(text.contains("Quality Assurance") && text.contains("Istanbul, Turkey")))
                return false;
        }
        return true;
    }

    public void clickViewRole() {
        driver.findElements(viewRoleBtn).get(0).click();
    }
}
