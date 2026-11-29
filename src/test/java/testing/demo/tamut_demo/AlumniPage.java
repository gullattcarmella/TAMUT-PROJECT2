package testing.demo.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AlumniPage {

    WebDriver driver;

    @FindBy(linkText = "Order Alumni Brick")
    private WebElement alumniBrickLink;

    @FindBy(linkText = "Join the Alumni Association")
    private WebElement joinAssociationLink;

    @FindBy(linkText = "Update Alumni Information")
    private WebElement updateInformationLink;

    @FindBy(partialLinkText = "Women for A&M")
    private WebElement womenLink;

    public AlumniPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public WebElement getAlumniBrickLink() {
        return alumniBrickLink;
    }

    public WebElement getJoinAssociationLink() {
        return joinAssociationLink;
    }

    public WebElement getUpdateInformationLink() {
        return updateInformationLink;
    }

    public WebElement getWomenLink() {
        return womenLink;
    }

    public void clickWomen() {
        womenLink.click();
    }
}