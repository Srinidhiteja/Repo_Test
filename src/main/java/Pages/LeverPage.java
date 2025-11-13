package Pages;

import org.openqa.selenium.WebDriver;

public class LeverPage extends BasePage {

    public LeverPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLeverPage() {
        return driver.getCurrentUrl().contains("jobs.lever.co");
    }
}
