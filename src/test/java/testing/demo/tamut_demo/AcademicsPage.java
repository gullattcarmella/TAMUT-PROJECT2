package testing.demo.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.JavascriptExecutor;

public class AcademicsPage {

    WebDriver driver;

    @FindBy(linkText = "Undergraduate Programs")
    private WebElement undergraduateLink;

    @FindBy(linkText = "Graduate Programs")
    private WebElement graduateLink;

    @FindBy(linkText = "Doctorate Program")
    private WebElement doctorateLink;

    @FindBy(linkText = "Online Programs")
    private WebElement onlineLink;

    @FindBy(xpath = "//a[contains(@href, 'computer-science') and contains(., 'Learn More')]")
    private WebElement computerScienceLink;

    public AcademicsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public WebElement getUndergraduateLink() {
        return undergraduateLink;
    }

    public WebElement getGraduateLink() {
        return graduateLink;
    }

    public WebElement getDoctorateLink() {
        return doctorateLink;
    }

    public WebElement getOnlineLink() {
        return onlineLink;
    }

    public void clickComputerScience() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);",
                computerScienceLink);

        computerScienceLink.click();
    }
}