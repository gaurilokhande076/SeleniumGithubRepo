package Alert_PopUP_Tutorial;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertOperations {

	public static void main(String[] args) throws InterruptedException
	{
		// return type of alert is alert interface
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/alerts");
		
		Thread.sleep(5000);
	
		
		driver.findElement(By.id("promtButton")).click();
		
		Alert a = driver.switchTo().alert();
		
		String s = a.getText();
		
		System.out.println(s);
		
		a.sendKeys("Hello");
		
		Thread.sleep(5000);
		
		a.accept();
		
		//a.dismiss();

		
	}
	
	
}
