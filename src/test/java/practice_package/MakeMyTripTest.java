package practice_package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MakeMyTripTest {
	
	public static void main(String[] args) {
	

	String monthAndYear = "July 2026";
	int date = 20;
	
	ChromeOptions option = new ChromeOptions();
	option.addArguments("--disable-notifications");
	
	//launch browser
	WebDriver driver = new ChromeDriver(option);
	
	//maximize window
	driver.manage().window().maximize();
	
	//wait for page load
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://www.makemytrip.com/");
	driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
	
	driver.findElement(By.xpath("//img[@alt='minimize']")).click();
	
	driver.navigate().refresh();
	
	driver.findElement(By.xpath("//p[@data-cy='departureDate']")).click();
	
	for(;;)
	{
		try {
			driver.findElement(By.xpath("//div[text()='"+monthAndYear+"']/ancestor::div[@class='DayPicker-Month']/descendant::p[text()='"+date+"']")).click();
			break;
		}
		catch (Exception e) {
			
			driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
		}
	}
	

	
	
}
}
