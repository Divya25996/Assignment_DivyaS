package selenium_dec7_assignment;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Question_Alert {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver= new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_845984b1-ad93-430a-846d-78099578ebbe.html"); //navigate to url
		Thread.sleep(5000);
		
		driver.findElement(By.id("simpleAlert")).click();
		Thread.sleep(2000);
		Alert simplebox = driver.switchTo().alert();
		System.out.println(simplebox.getText());
		simplebox.accept();
		Thread.sleep(2000);
		
		driver.findElement(By.name("confirmAlert")).click();
		Thread.sleep(2000);
		Alert confirmbox = driver.switchTo().alert();
		System.out.println(confirmbox.getText());
		simplebox.dismiss();
		Thread.sleep(2000);
		
		driver.findElements(By.tagName("button")).get(2).click();
		Thread.sleep(2000);
		Alert promptbox = driver.switchTo().alert();
		System.out.println(promptbox.getText());
		Thread.sleep(2000);
		promptbox.sendKeys("Divya");
		Thread.sleep(2000);
		simplebox.accept();
		Thread.sleep(2000);
		
		String resulttext = driver.findElement(By.id("result")).getText();
		System.out.println(resulttext);
		Thread.sleep(2000);
		if(resulttext.contains("Divya"))
		{
			System.out.println("Result is verified : "+resulttext);
		}
		else
		{
			System.out.println("Result is false: "+resulttext);
		}	

	}

}
