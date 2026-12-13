package selenium_dec10;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_dec10_Slider {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium"); //navigate to url
		Thread.sleep(5000);
		
		WebElement left = driver.findElement(By.className("thumb-left"));
		WebElement right = driver.findElement(By.className("thumb-right"));
	
		for(int i =1;i<=30;i++)
			left.sendKeys(Keys.ARROW_RIGHT);
		
		Thread.sleep(2000);
		for(int i =1;i<=20;i++)
			right.sendKeys(Keys.ARROW_LEFT);
		
		
		
	
	}

}
