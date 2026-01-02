package base;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class TestBase {
	//initializing the webdriver
	protected WebDriver driver;
	//creating the object of the properties file to read the config.properties
	Properties prop;
	public void seturl() throws IOException {
		FileReader fle=new FileReader("D:\\SDET\\Automation\\MACHINE_TEST_AKASH_A_J\\src\\test\\resources\\config.properties");
		prop=new Properties();
		prop.load(fle);
	}
	@BeforeTest
	//giving the driver implicit wait , maximize and url(for the browser to asses the link)
	public void brow() throws IOException {
		seturl();
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(prop.getProperty("url"));
	}
	@AfterTest
	//used for closing the browser
	public void quitBrowser() {
		if(driver!=null) {
			driver.quit();
		}
	}
}
