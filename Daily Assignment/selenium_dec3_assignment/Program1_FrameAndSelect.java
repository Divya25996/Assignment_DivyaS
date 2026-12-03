package selenium_dec3_assignment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Program1_FrameAndSelect {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_bf5a5ffc-199b-4418-bd12-3831fe417c43.html"); //navigate to url
		Thread.sleep(5000);
		
		WebElement colourFrame = driver.findElement(By.id("colorFrame"));
		driver.switchTo().frame(colourFrame);
		WebElement dropdown = driver.findElement(By.id("colorDropdown"));
		Select colourdropdown = new Select(dropdown);
		colourdropdown.selectByValue("green");
		Thread.sleep(5000);
		
		driver.switchTo().defaultContent();
		
		

	}

}
