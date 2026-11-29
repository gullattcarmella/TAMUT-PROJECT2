package testing.demo.tamut_demo;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage {

    private WebDriver driver;
    private final String URL = "https://tamut.edu";

    @FindBy(id = "searchBox")
    private WebElement searchBox;
    
    @FindBy(xpath = "//a[@title ='About TAMUT']")
    private WebElement aboutMenu;
    
    @FindBy(linkText = "Visit Us")
    private WebElement visitUsItem;
    
    @FindBy(linkText = "Academics")
    private WebElement academicsMenu;
    
    @FindBy(linkText = "Alumni & Friends")
    private WebElement alumniMenu;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get(URL);
        pause();
    }

    public void sendKeys2SearchBox(String searchInput) {
        searchBox.sendKeys(searchInput + Keys.ENTER);
        pause();
    }
    
    public void hoverOverAbout() {
        Actions actions = new Actions(driver);
        actions.moveToElement(aboutMenu).perform();
        pause();
    }
    
    public void clickVisitUs() {
        visitUsItem.click();
        pause();
    }
    
    public void clickAcademics() {
        academicsMenu.click();
        pause();
    }
    
    public void clickAlumni() {
        alumniMenu.click();
        pause();
    }

    public void quit() {
        driver.quit();
    }
    
    public void pause() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}