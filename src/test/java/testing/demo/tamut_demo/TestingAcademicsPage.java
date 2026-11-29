package testing.demo.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TestingAcademicsPage {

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
    public void testAcademics() {

        mainPage.clickAcademics();

        AcademicsPage academicsPage = new AcademicsPage(driver);

        assertTrue(academicsPage.getUndergraduateLink().isDisplayed());
        assertTrue(academicsPage.getGraduateLink().isDisplayed());
        assertTrue(academicsPage.getDoctorateLink().isDisplayed());
        assertTrue(academicsPage.getOnlineLink().isDisplayed());

        academicsPage.clickComputerScience();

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

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterClass
    public void tearDownClass() {
        System.out.println("All Academics tests completed.");
    }
}