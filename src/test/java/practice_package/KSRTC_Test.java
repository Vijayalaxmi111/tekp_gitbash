package practice_package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KSRTC_Test {

	public static void main(String[] args) {
		
		//launch browser
				WebDriver driver = new ChromeDriver();
				
				//maximize window
				driver.manage().window().maximize();
				
				//wait for page load
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
				//navigate to appln
				driver.get("https://ksrtc.in/");	
				
				//click on 'Date of Journey' calender
				driver.findElement(By.id("imgDepartDate")).click();
								
				
				//select current date
				WebElement ele = driver.findElement(By.xpath("//span[text()='November']/ancestor::div[@class='ui-datepicker-group ui-datepicker-group-first']/descendant::a[text()='27']"));
	
				Actions act = new Actions(driver);
				act.scrollToElement(ele).perform();
				 ele.click();
	
	
	}
}
