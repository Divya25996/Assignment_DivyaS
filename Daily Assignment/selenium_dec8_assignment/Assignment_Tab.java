package selenium_dec8_assignment;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_Tab {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_4b0b4df8-a360-4fbb-8b55-2eb485b694c1.html");
		Thread.sleep(5000);
		
		String maintitle= driver.getTitle();
		Thread.sleep(2000);
		if(maintitle.contains("Main Browser Window"))
		{
			System.out.println("Main title verified: "+maintitle);
		}
		else
		{
			System.out.println("Main title verification failed");
		}
		String mainWindow = driver.getWindowHandle();
		
		driver.findElement(By.id("openWindow")).click();
		Thread.sleep(2000);
		Set<String>windows = driver.getWindowHandles();
		for(String wind :windows)
		{
			Thread.sleep(2000);
			driver.switchTo().window(wind);
			String selTitle = driver.getTitle();
			if(selTitle.contains("Selenium Assignment"))
			{
				Thread.sleep(2000);
				System.out.println("New window title verified :" +selTitle);
				
				WebElement username = driver.findElement(By.id("username"));
				username.sendKeys("divya25996");
				Thread.sleep(2000);
				
				WebElement password = driver.findElement(By.id("password"));
				password.sendKeys("divya@123");
				Thread.sleep(2000);
				
				driver.findElement(By.id("submitBtn")).click();
				Thread.sleep(2000);
				
				String resulttext = driver.findElement(By.id("result")).getText();
				if(resulttext.contains("Welcome, divya25996"))
				{
					System.out.println("Result is verified : "+resulttext);
				}
				else
				{
					System.out.println("Result is false: "+resulttext);
				}	
				
				driver.close();			
			}
		}	
		driver.switchTo().window(mainWindow);
		System.out.println("Back to main window");
	}

}
