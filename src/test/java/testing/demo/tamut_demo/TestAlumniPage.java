package testing.demo.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TestAlumniPage {

    private WebDriver driver;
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
    public void testAlumni() {

        mainPage.clickAlumni();

        AlumniPage alumniPage = new AlumniPage(driver);

        assertTrue(alumniPage.getAlumniBrickLink().isDisplayed());
        SoftAssert softAssert = new SoftAssert();

        try {
            softAssert.assertTrue(
                alumniPage.getJoinAssociationLink().isDisplayed(),
                "Join the Alumni Association link is not displayed.");
        } catch (org.openqa.selenium.NoSuchElementException e) {
            softAssert.fail("Join the Alumni Association link is missing.");
        }
        assertTrue(alumniPage.getUpdateInformationLink().isDisplayed());
        assertTrue(alumniPage.getWomenLink().isDisplayed());

        alumniPage.clickWomen();

        WomenPage womenPage = new WomenPage(driver);

        assertTrue(womenPage.getDonationLink().isDisplayed());
        assertTrue(womenPage.getJoinWomenLink().isDisplayed());
        assertTrue(womenPage.isTitleCorrect());
        
        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterClass
    public void tearDownClass() {
        System.out.println("All Alumni tests completed.");
    }
}
