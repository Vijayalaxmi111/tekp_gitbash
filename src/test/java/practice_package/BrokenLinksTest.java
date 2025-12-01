package practice_package;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinksTest {

	public static void main(String[] args) throws Exception, URISyntaxException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://uidai.gov.in/en/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//step1: get all the links
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		System.out.println(links.size());
		
		URL url = null;
		int statusCode = 0;
		
//		step2: get attribute of the link
		for(WebElement eachLink : links)
		{
			String link = eachLink.getDomAttribute("href");
			
			//step3: navigate to each & every link(open the url)
			url = new URI(link).toURL();
			
			//step4: check the connection
			
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			
			statusCode =conn.getResponseCode();
			
			if(statusCode>=400 && url!=null)
			{
				System.out.println(link+" "+statusCode);
			}
//			else {
//				System.out.println(link+" is not broken link");
//			}
		}
		
		
	}
}
