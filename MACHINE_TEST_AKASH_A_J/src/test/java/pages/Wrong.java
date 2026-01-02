package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrong {
	//for webdriver(initializing the driver) and webdriverwait
	WebDriver driver;
	WebDriverWait wait;
	public Wrong(WebDriver driver) {
		this.driver=driver;
		//explicit wait
		wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	}
	//clicking the signin button
	public void wsignup() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='text-gray-600 hover:text-green-600 font-medium']"))).click();
	}
	//for entering the username
	public void wusrname(String uname) {
		WebElement user=driver.findElement(By.xpath("//input[@placeholder='Email address']"));
		user.sendKeys(uname);
	}
	//for entering the password
	public void wpassw(String pass) {
		WebElement password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		password.sendKeys(pass);
	}
	//for clicking the sign in button
	public void wclksignin() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Sign In']"))).click();
		
	}
}
