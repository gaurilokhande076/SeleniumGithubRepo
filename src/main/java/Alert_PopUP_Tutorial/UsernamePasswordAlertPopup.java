package Alert_PopUP_Tutorial;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsernamePasswordAlertPopup {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		driver.findElement(By.id("confirmbtn")).click();
		
		//switch to alert window
		
		Alert alt = driver.switchTo().alert();
		
		String s = alt.getText();
		System.out.println(s);

		Thread.sleep(5000);
		
		//alt.accept();
		
		alt.dismiss();
		
		
		
		
		

	}

}
