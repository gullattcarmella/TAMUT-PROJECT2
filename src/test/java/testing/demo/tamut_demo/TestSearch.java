package testing.demo.tamut_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TestSearch {

    WebDriver driver;
    private MainPage mainPage;

    @BeforeClass
    public void setupClass() {
        System.setProperty("webdriver.chrome.driver",
                "drivers/chromedriver.exe");
    }

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
        mainPage.open();
    }

    @Test
    public void testSearchCS() {

        mainPage.sendKeys2SearchBox("Computer Science");

        SearchPage searchPage = new SearchPage(driver);

        WebElement csHyperLink = searchPage.getCsHyperLink();

        assertTrue(csHyperLink.isDisplayed());

        csHyperLink.click();
        
        System.out.println("Current URL: " + driver.getCurrentUrl());

        ComputerSciencePage csPage = new ComputerSciencePage(driver);

        assertTrue(csPage.getAccreditationLink().isDisplayed());
        assertTrue(csPage.getFacultyLink().isDisplayed());
        assertTrue(csPage.getApplyHereLink().isDisplayed());
        assertTrue(csPage.getVisitUsLink().isDisplayed());

        csPage.clickVisitUs();

        VisitUsPage visitUsPage = new VisitUsPage(driver);

        assertTrue(visitUsPage.getUpcomingEventsLink().isDisplayed());
        assertTrue(visitUsPage.isCampusTourDisplayed());
        assertTrue(visitUsPage.isVirtualTourDisplayed());
        assertTrue(visitUsPage.isTitleCorrect());
    }
    
    @Test
    public void testSearchWomen() {

        mainPage.sendKeys2SearchBox("Women");

        SearchPage searchPage = new SearchPage(driver);

        WebElement womenHyperLink = searchPage.getWomenHyperLink();

        assertTrue(womenHyperLink.isDisplayed());

        womenHyperLink.click();

        WomenPage womenPage = new WomenPage(driver);

        assertTrue(womenPage.getDonationLink().isDisplayed());
        assertTrue(womenPage.getJoinWomenLink().isDisplayed());
        assertTrue(womenPage.isTitleCorrect());
    }

    @Test(enabled = false)
    public void testSearchBusiness() {

        mainPage.sendKeys2SearchBox("Business");

        WebElement businessHyperLink = driver.findElement(
            By.xpath("//a[contains(@href, 'business-administration')]"));

        assertTrue(businessHyperLink.isDisplayed());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @AfterClass
    public void tearDownClass() {
        System.out.println("All Visit Us tests completed.");
    }
    
}
