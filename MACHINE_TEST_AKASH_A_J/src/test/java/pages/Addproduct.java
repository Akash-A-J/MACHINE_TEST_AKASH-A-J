package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Addproduct {
	//for webdriver(initializing the driver) and webdriverwait
	WebDriver driver;
	WebDriverWait wait;
	public Addproduct(WebDriver driver) {
		this.driver=driver;
		//explicit wait
		wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	}
	//webelement for addbutton
	public void addprobtn() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='bg-green-600 text-white px-4 py-2 rounded-lg hover:bg-green-700 transition-colors flex items-center gap-2']"))).click();
		
	}
	//webelement for product name 
	public void prdname(String pname) {
		WebElement proname=driver.findElement(By.xpath("//input[@name='name']"));
		proname.sendKeys(pname);
		
	}
	//webelement for category 
	public void cat(String cname) {
		WebElement caname=driver.findElement(By.xpath("//input[@name='category']"));
		caname.sendKeys(cname);
	}
	//webelement for tag
	public void tag(String tname) {
		WebElement taname=driver.findElement(By.xpath("//input[@name='tagline']"));
		taname.sendKeys(tname);
	}
	//webelement for description
	public void des(String dname) {
		WebElement diname=driver.findElement(By.xpath("//input[@name='tagline']"));
		diname.sendKeys(dname);
	}
	//webelement for price
	public void price(String pr) {
		WebElement pric=driver.findElement(By.xpath("//input[@name='price']"));
		pric.sendKeys(pr);
	}
	//webelement for discount
	public void dis(String discount) {
		WebElement disc=driver.findElement(By.xpath("//input[@name='discountPercentage']"));
		disc.sendKeys(discount);
	}
	
}
