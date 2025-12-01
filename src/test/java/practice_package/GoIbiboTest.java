package practice_package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class GoIbiboTest {

	public static void main(String[] args) {
		
		String monthAndYear = "June 2026";
		int date = 25;
		
		
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		
		//launch browser
		WebDriver driver = new ChromeDriver(option);
		
		//maximize window
		driver.manage().window().maximize();
		
		//wait for page load
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to appln
		driver.get("https://www.goibibo.com/");
		
		driver.findElement(By.xpath("//span[@class='logSprite icClose']")).click();
		
		driver.findElement(By.xpath("//span[text()='Departure']")).click();
		
		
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
