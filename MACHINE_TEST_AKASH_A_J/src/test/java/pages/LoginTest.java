package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginTest {
	WebDriver driver;
	WebDriverWait wait;
	public LoginTest(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	}
	//webelement for signup button
	public void signup() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='text-gray-600 hover:text-green-600 font-medium']"))).click();
	}
	//webelement for username
	public void usrname(String uname) {
		WebElement user=driver.findElement(By.xpath("//input[@placeholder='Email address']"));
		user.clear();
		user.sendKeys(uname);
	}
	//webelement for password
	public void passw(String pass) {
		WebElement password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		password.clear();
		password.sendKeys(pass);
	}
	//webelement for click signin
	public void clksignin() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Sign In']"))).click();
		
	}

}
