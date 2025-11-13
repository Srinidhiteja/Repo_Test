package Pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(xpath = "//a[contains(text(),'Company')]")
    WebElement companyMenu;

    @FindBy(xpath = "//a[contains(text(),'Careers')]")
    WebElement careersSubMenu;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHomePageOpened() {
        return driver.getTitle().contains("Insider");
    }

    public void navigateToCareers() {
        companyMenu.click();
        careersSubMenu.click();
    }
}

