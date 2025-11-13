package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CareersPage extends BasePage {

    @FindBy(id = "career-our-location")
    WebElement locationsBlock;

    @FindBy(id = "career-find-our-calling")
    WebElement teamsBlock;

    @FindBy(xpath = "//h2[contains(text(),'Life at Insider')]")
    WebElement lifeAtInsiderBlock;

    @FindBy(xpath = "//a[contains(@href,'quality-assurance')]")
    WebElement qaLink;

    @FindBy(xpath = ".//*[text()='See all teams']")
    WebElement seeAllTeams;

    public CareersPage(WebDriver driver) {
        super(driver);
    }

    public boolean areAllBlocksDisplayed() {
        return locationsBlock.isDisplayed() && teamsBlock.isDisplayed() && lifeAtInsiderBlock.isDisplayed();
    }

    public void goToQAPage() {
        qaLink.click();
    }
}
