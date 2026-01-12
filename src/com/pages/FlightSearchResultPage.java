package com.pages;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlightSearchResultPage {
	WebDriver driver;

	public FlightSearchResultPage(WebDriver driver) {
		super();
		this.driver = driver;
	}
	public void closeFlightResultsPopup() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    try {
	        // Locate the popup close button
	        WebElement closeBtn = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//span[contains(@class,'overlayCrossIcon')]")
	                )
	        );

	        // Click using JS to avoid overlay issues
	        js.executeScript("arguments[0].click();", closeBtn);

	        System.out.println("Flight results popup closed successfully!");
	    } catch (Exception e) {
	        System.out.println("No popup found, or already closed.");
	    }
	}
public void selectFirstOptionFronSerchResult() {
	System.out.println("inside selectFirstOptionFronSerchResult ");
//	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	WebElement flightDetails = wait.until(
//	        ExpectedConditions.elementToBeClickable(
//	                By.xpath("//span[contains(@class,'boldFont') and text()='Air India']")
//	        )
//	);
	System.out.println("selected first flight");
	//flightDetails.click();

	
	
}

public void bookNowButton() throws TimeoutException {
	System.out.println("inside bookNowButton");
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement bookNow = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//button[normalize-space()='Book Now']")
	        )
	);
	((JavascriptExecutor) driver).executeScript("arguments[0].click();", bookNow);


}

public void clickContinueToCheckReturnDEetail() {
	System.out.println("clickingContinue");
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	By continueBtn = By.xpath("//button[normalize-space()='CONTINUE' or normalize-space()='Continue']");

	WebElement continueButton = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(continueBtn)
	);

	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].scrollIntoView(true);", continueButton);
	
	
	js.executeScript("arguments[0].click();", continueButton);

	System.out.println("Done");
}

public void bookTicket() {
	System.out.println("inside final book ");
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	JavascriptExecutor js = (JavascriptExecutor) driver;

	WebElement bookNow = wait.until(
	        ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//button[normalize-space()='BOOK NOW']")
	        )
	);

	wait.until(d -> bookNow.isEnabled());

	js.executeScript(
	        "document.querySelectorAll('div').forEach(d => {" +
	        "if (getComputedStyle(d).zIndex > 1000) d.style.pointerEvents='none';" +
	        "});"
	);

	js.executeScript("arguments[0].scrollIntoView({block:'center'});", bookNow);
	js.executeScript("arguments[0].click();", bookNow);

	System.out.println("done");
}
}




