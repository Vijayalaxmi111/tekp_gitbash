package practice_package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedbusTest {

	
public static void main(String[] args) {
		
		//launch browser
		WebDriver driver = new ChromeDriver();
		
		//maximize window
		driver.manage().window().maximize();
		
		//wait for page load
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to appln
		driver.get("https://www.redbus.in/");
		
		//click on 'Date of Journey' calender
		driver.findElement(By.xpath("//span[text()='Date of Journey']")).click();
		
		//select current date
		driver.findElement(By.xpath("//span[text()='27']")).click();

	}
}
