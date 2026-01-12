package com.testcases;

import java.util.concurrent.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ReportManager;
import com.pages.BookFlight;
import com.pages.FlightSearchResultPage;
import com.pages.HomePage;
//import io.github.bonigarcia.wdm.WebDriverManager;

public class LunchTest {
	HomePage homepage;
	FlightSearchResultPage resultPage;
    BookFlight bookFlight;
	

    WebDriver driver;
    @BeforeTest
    public void setup() {
        ReportManager.setupReport();
        ReportManager.test = ReportManager.extent.createTest("GoIbibo Flight Booking Test");
        // initialize WebDriver
    }
    @Test
   // @Parameters({"appURL"})
    @Parameters({
        "appURL",
        
        "adult1FirstName", "adult1LastName", "adult1Gender", "adult1FFAirline", "adult1FFNo",
        
        "child1FirstName", "child1LastName", "child1Gender",
        
    })
    public void launchApp(String url,String adult1FirstName, String adult1LastName, String adult1Gender, String adult1FFAirline, String adult1FFNo,
    	   	    String child1FirstName, String child1LastName, String child1Gender
    	    ) throws TimeoutException, InterruptedException {

    	System.out.println("Inside launchApp");
    	System.out.println("url is "+url);
       	driver = new FirefoxDriver();
        System.out.println("Driver launched");
        // Maximize window and open URL
        driver.manage().window().maximize();
        System.out.println("Window maximized");
        driver.get(url);
        System.out.println("Launched URL: " + url);
         homepage=new HomePage(driver);
         homepage.CloseLoginPopup();
         homepage.SearchFlightDetailsSource();
         homepage.SearchFlightDetailsDestination();
         homepage.EnterTravelDate();
         homepage.EnterReturnDate();
         homepage.openPassengerPopupGoIbibo();
         homepage.selectPassengersAndClassGoIbibo(1, 1, 1, "Premium Economy");
         homepage.clickSearchButton();
        
         resultPage=new FlightSearchResultPage(driver);
         resultPage.closeFlightResultsPopup();
         resultPage.selectFirstOptionFronSerchResult();
         resultPage.bookNowButton();
         resultPage.clickContinueToCheckReturnDEetail();
         resultPage.bookTicket();
       
         bookFlight=new BookFlight(driver);
        // bookFlight.priceChangedPopUp();
         bookFlight.switchAndScrollToAbsoluteEnd();
         bookFlight.enterAdultPassengerDetails( 1, adult1FirstName, adult1Gender, adult1FFAirline, adult1FFNo);
         bookFlight.enterChildPassengerDetailsAll( 1, child1FirstName, child1LastName, child1Gender);
         bookFlight.submitDetails();
       
   
      

         
         // Quit driver
       // driver.quit();
    }
    @AfterTest
    public void tearDown() {
        driver.quit();
        //ReportManager.flushReport();
    }
}