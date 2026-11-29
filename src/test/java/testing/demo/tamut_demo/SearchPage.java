package testing.demo.tamut_demo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchPage {

    WebDriver driver;

    @FindBy(xpath = "(//a[contains(@class, 'gs-title') and contains(., 'Computer Science')])[1]")
    private WebElement csHyperLink;

    @FindBy(xpath = "(//a[contains(@class, 'gs-title') and contains(., 'Women')])[1]")
    private WebElement womenHyperLink;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public WebElement getCsHyperLink() {
        WebDriverWait wait = new WebDriverWait(driver,
                Duration.ofSeconds(15));

        return wait.until(
            ExpectedConditions.elementToBeClickable(csHyperLink));
    }

    public WebElement getWomenHyperLink() {
        WebDriverWait wait = new WebDriverWait(driver,
                Duration.ofSeconds(15));

        return wait.until(
            ExpectedConditions.elementToBeClickable(womenHyperLink));
    }
}