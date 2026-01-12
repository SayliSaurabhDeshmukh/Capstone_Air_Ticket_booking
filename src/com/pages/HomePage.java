package com.pages;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import org.openqa.selenium.Keys;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {
		super();
		this.driver = driver;
	}
	
	public void CloseLoginPopup() {
		WebElement closeBtn = driver.findElement(By.xpath("//span[@class='logSprite icClose']"));
		System.out.println(" Closing popup");
		closeBtn.click();
		System.out.println("closed login popup");

	}
	public void SearchFlightDetailsSource() {
		System.out.println("Inside SearchFlightDetails");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Click From dropdown
	    WebElement fromField = wait.until(
	        ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='From']/following::input[1]"))
	    );
	    fromField.click();
	    System.out.println("Clicked From field");

	    // Enter city
	    fromField.sendKeys("Pune");
	    System.out.println("Entered city");

	    // Wait & Select city from suggestions
	    WebElement selectCity = wait.until(
	        ExpectedConditions.elementToBeClickable(By.xpath("//p[contains(text(),'Pune')]"))
	    );
	    selectCity.click();
	    System.out.println("City selected");

	}
	
	public void SearchFlightDetailsDestination() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    System.out.println("Selecting TO city...");

	    // 1. Click the TO input field
	    WebElement toField = wait.until(
	        ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='To']/following::input[1]"))
	    );
	    toField.click();
	    System.out.println("Clicked To field");

	    // 2. Type the city
	    toField.sendKeys("Mumbai");
	    System.out.println("Entered city");

	    // 3. Select "Mumbai, India" from suggestion list
	    WebElement cityOption = wait.until(
	        ExpectedConditions.elementToBeClickable(By.xpath("//p[contains(text(),'Mumbai, India')]"))
	    );
	    cityOption.click();
	    System.out.println("To city selected");
	}
	
	public void EnterTravelDate() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // ---- 1. Generate Tomorrow's Date Number (only day) ----
	    LocalDate tomorrow = LocalDate.now().plusDays(1);
	    String dayText = String.valueOf(tomorrow.getDayOfMonth());

	    System.out.println("Tomorrow date number: " + dayText);

	    // ---- 2. Click Departure field ----
	    WebElement departureField = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//label[@for='departure']"))
	    );
	    departureField.click();
	    System.out.println("Departure calendar opened");

	    // ---- 3. Click tomorrow's date (your HTML) ----
	    WebElement tomorrowDate = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//div[@class='dateInnerCell']/p[text()='" + dayText + "']")
	            )
	    );
	    tomorrowDate.click();

	    System.out.println("Tomorrow's date selected successfully");
	}

	
	public void EnterReturnDate() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // tomorrow's date
	    LocalDate tomorrow = LocalDate.now().plusDays(2);
	    int day = tomorrow.getDayOfMonth();

	    // --- 1. OPEN RETURN CALENDAR ---
	    WebElement returnField = wait.until(
	        ExpectedConditions.elementToBeClickable(
	            By.xpath("//p[@data-cy='returnDefaultText']")
	        )
	    );
	    returnField.click();

	    // --- 2. CLICK RETURN DATE ---
	    WebElement returnDate = wait.until(
	        ExpectedConditions.elementToBeClickable(
	            By.xpath("//div[@class='dateInnerCell']/p[text()='" + day + "']")
	        )
	    );
	    returnDate.click();

	    System.out.println("Return date selected successfully");
	}
	
	public void selectPassengersAndClassGoIbibo(int adults, int children, int infants, String travelClassText) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    // 1. Open the Travellers popup
	    WebElement travellersField = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//input[@data-cy='travellers']"))
	    );
	    js.executeScript("arguments[0].scrollIntoView(true);", travellersField);
	    js.executeScript("arguments[0].click();", travellersField);
	    System.out.println("Traveller popup opened");

	    // 2. Wait for popup to be fully visible
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'fltTravellers')]")));

	    // 3. Select Adults
	    WebElement adultLi = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//li[@data-cy='adults-" + adults + "']"))
	    );
	    js.executeScript("arguments[0].click();", adultLi);

	    // 4. Select Children
	    WebElement childLi = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//li[@data-cy='children-" + children + "']"))
	    );
	    js.executeScript("arguments[0].click();", childLi);

	    // 5. Select Infants
	    WebElement infantLi = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//li[@data-cy='infants-" + infants + "']"))
	    );
	    js.executeScript("arguments[0].click();", infantLi);

	    // 6. Select Travel Class
	    WebElement classLi = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//ul[contains(@class,'classSelect')]/li[contains(text(),'" + travelClassText + "')]"))
	    );
	    js.executeScript("arguments[0].click();", classLi);

	    // 7. Click Apply button
	    WebElement applyBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-cy='travellerApplyBtn']"))
	    );
	    js.executeScript("arguments[0].click();", applyBtn);

	    System.out.println("Passengers and travel class selected successfully!");
	}

	public void openPassengerPopupGoIbibo() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    // 1. Locate the label containing the input
	    WebElement travellersLabel = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//label[@for='travellers']"))
	    );

	    // 2. Scroll into view
	    js.executeScript("arguments[0].scrollIntoView(true);", travellersLabel);

	    // 3. Click the label using JS
	    js.executeScript("arguments[0].click();", travellersLabel);

	    // 4. Wait for the popup to appear
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'fltTravellers')]")));

	    System.out.println("Passenger popup opened successfully!");
	}

	public void clickSearchButton() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Wait until Search button is clickable
	    WebElement searchBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'widgetSearchBtn')]"))
	    );

	    // Click the button
	    searchBtn.click();

	    System.out.println("Search button clicked successfully!");
	}



}
