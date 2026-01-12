package com.pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BookFlight {
	public BookFlight(WebDriver driver) {
		super();
		this.driver = driver;
	}

	WebDriver driver;
	

	public void switchAndScrollToAbsoluteEnd() {
	    try {
	        // Step 1: Switch to new window
	        String parent = driver.getWindowHandle();
	        for (String win : driver.getWindowHandles()) {
	            if (!win.equals(parent)) {
	                driver.switchTo().window(win);
	                break;
	            }
	        }
	        // ✅ ADD THIS LINE RIGHT HERE
	        System.out.println("Current URL: " + driver.getCurrentUrl());

	        Thread.sleep(4000);

	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        double previousScroll = -1;

	        while (true) {
	            double currentScroll = ((Number) js.executeScript(
	                    "return window.pageYOffset")).doubleValue();

	            double viewport = ((Number) js.executeScript(
	                    "return window.innerHeight")).doubleValue();

	            js.executeScript("window.scrollBy(0, arguments[0]);",
	                    viewport - 150);

	            Thread.sleep(1200);

	            double newScroll = ((Number) js.executeScript(
	                    "return window.pageYOffset")).doubleValue();

	            if (newScroll == currentScroll || newScroll == previousScroll) {
	                break;
	            }

	            previousScroll = currentScroll;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public void enterChildPassengerDetailsAll(
	       
	        int childIndex,         // 1 for first child, 2 for second child
	        String firstMiddleName,
	        String lastName,
	        String gender           // "MALE" or "FEMALE"
	) {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // 1️⃣ Locate child container by index
	        WebElement childContainer = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("(//div[contains(@class,'childItem')])[" + childIndex + "]")
	                )
	        );

	        // 2️⃣ Enter First & Middle Name
	        WebElement firstNameField = childContainer.findElement(
	                By.xpath(".//input[@placeholder='First & Middle Name']")
	        );
	        firstNameField.clear();
	        firstNameField.sendKeys(firstMiddleName);

	        // 3️⃣ Enter Last Name
	        WebElement lastNameField = childContainer.findElement(
	                By.xpath(".//input[@placeholder='Last Name']")
	        );
	        lastNameField.clear();
	        lastNameField.sendKeys(lastName);

	        // 4️⃣ Select Gender
	        String genderUpper = gender.toUpperCase();
	        WebElement genderRadio = childContainer.findElement(
	                By.xpath(".//label[.//span[text()='" + genderUpper + "']]")
	        );
	        wait.until(ExpectedConditions.elementToBeClickable(genderRadio));
	        genderRadio.click();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


	public void enterAdultPassengerDetails(
	 	      int adultIndex,          // 1 for first adult, 2 for second adult, etc.
	        String firstMiddleName,
	        String gender,           // "MALE" or "FEMALE"
	        String ffAirline,        // Frequent Flyer Airline
	        String ffNumber          // Frequent Flyer Number
	) {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // 1️⃣ Locate adult container by index
	        WebElement adultContainer = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("(//div[contains(@class,'adultItem')])[" + adultIndex + "]")
	                )
	        );

	        // 2️⃣ Enter First & Middle Name
	        WebElement nameField = adultContainer.findElement(
	                By.xpath(".//input[@placeholder='First & Middle Name']")
	        );
	        nameField.clear();
	        nameField.sendKeys(firstMiddleName);

	        // 3️⃣ Select Gender
	        String genderUpper = gender.toUpperCase();
	        WebElement genderRadio = adultContainer.findElement(
	                By.xpath(".//label[.//span[text()='" + genderUpper + "']]")
	        );
	        genderRadio.click();

	        // 4️⃣ Enter Frequent Flyer Airline
	        WebElement ffInput = adultContainer.findElement(
	                By.xpath(".//div[contains(@class,'dropdown__value-container')]//input")
	        );
	        ffInput.clear();
	        ffInput.sendKeys(ffAirline);
	        Thread.sleep(1500); // wait for dropdown options

	        WebElement ffOption = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//div[contains(@class,'dropdown__menu')]//div[contains(text(),'" + ffAirline + "')]")
	                )
	        );
	        ffOption.click();

	        // 5️⃣ Enter Frequent Flyer Number
	        WebElement ffNumberInput = adultContainer.findElement(
	                By.xpath(".//input[@placeholder='Frequent Flyer No']")
	        );
	        ffNumberInput.clear();
	        ffNumberInput.sendKeys(ffNumber);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public void priceChangedPopUp() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Locate the button using type attribute or visible text
		By consentContinueBtn = By.xpath("//button[@type='USERCONSENT' and contains(.,'CONTINUE')]");

		// Wait for it to be visible & clickable
		WebElement continueBtn = wait.until(
		        ExpectedConditions.elementToBeClickable(consentContinueBtn)
		);

		// Scroll into view
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", continueBtn);

		// Click using JS
		js.executeScript("arguments[0].click();", continueBtn);

		System.out.println("Consent CONTINUE clicked successfully");

		
	}
	public void addAdultTravellerDetails( String firstNameStr, String lastNameStr, String genderStr, String dobStr) throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    // 1️⃣ Locate the scrollable container
	    WebElement travellerContainer = wait.until(
	            ExpectedConditions.presenceOfElementLocated(By.cssSelector("div#TRAVELLER_DETAIL.oneCard-element"))
	    );

	    // 2️⃣ Scroll gradually to bottom
	    js.executeScript(
	            "var container = arguments[0];" +
	            "container.scrollTop = 0;" +
	            "var step = 100;" +
	            "var scrollHeight = container.scrollHeight;" +
	            "var i = 0;" +
	            "var interval = setInterval(function() {" +
	            "  container.scrollTop += step;" +
	            "  i += step;" +
	            "  if(i >= scrollHeight) clearInterval(interval);" +
	            "}, 50);",
	            travellerContainer
	    );

	    // Small wait for content to render
	    Thread.sleep(1000);

	    // 3️⃣ Locate + ADD NEW ADULT button inside wrapper_ADULT
	    WebElement addAdultBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//div[@id='wrapper_ADULT']//button[contains(@class,'addTravellerBtn')]")
	            )
	    );

	    // Scroll button into view
	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", addAdultBtn);

	    // 4️⃣ Click + ADD NEW ADULT button using JS
	    js.executeScript("arguments[0].click();", addAdultBtn);

	    // 5️⃣ Wait for First Name field
	    WebElement firstName = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='First Name']"))
	    );
	    firstName.sendKeys(firstNameStr);

	    // 6️⃣ Last Name
	    WebElement lastName = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
	    lastName.sendKeys(lastNameStr);

	    // 7️⃣ Gender
	    WebElement gender = driver.findElement(By.xpath("//span[text()='" + genderStr + "']"));
	    js.executeScript("arguments[0].click();", gender);

	    // 8️⃣ DOB
	    WebElement dob = driver.findElement(By.xpath("//input[@placeholder='DD/MM/YYYY']"));
	    dob.sendKeys(dobStr);

	    System.out.println("Adult traveller details added successfully");
	}


public void submitDetails() {
	
	    try {
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    
	    	WebElement continueBtn = wait.until(
	    		    ExpectedConditions.elementToBeClickable(
	    		        By.xpath("//button[contains(@class,'buttonPrimary') and text()='Continue']")
	    		    )
	    		);
	        continueBtn.click();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

}
	
