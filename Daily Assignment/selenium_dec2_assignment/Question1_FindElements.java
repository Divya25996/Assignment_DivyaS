package selenium_dec2_assignment;
import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Question1_FindElements {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_d3ff7925-9ebc-4df2-aeb7-4df8fd205090.html");
		Thread.sleep(5000);
		
		WebElement Username = driver.findElement(By.id("username"));
		Username.sendKeys("gsit");
		Thread.sleep(2000);
		
		WebElement Password = driver.findElement(By.name("pass"));
		Password.sendKeys("gsit@123");
		Thread.sleep(2000);
		
		List<WebElement>colours = driver.findElements(By.name("color"));
		for (int i = 0; i < colours.size(); i++) 
		{
            colours.get(i).click();
            Thread.sleep(2000);
		}
	}
}
