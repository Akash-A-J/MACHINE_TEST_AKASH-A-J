package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SellerDashboard {
	//for webdriver(initializing the driver) and webdriverwait
	WebDriver driver;
	WebDriverWait wait;
	public SellerDashboard(WebDriver driver) {
		this.driver=driver;
		//explicit wait
		wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	}
	//webelement for dashboard to check if it is there or not
	public boolean dashview() {
		return wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Dashboard']"))).isDisplayed();
	}
	//webelement for dashboard click
	public void dashclk() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Dashboard']"))).click();
	}
	
	
}
