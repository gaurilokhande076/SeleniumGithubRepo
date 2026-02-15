package WindowHandlesTutorial17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment1 {

	public static void main(String[] args) throws InterruptedException
	{
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://in.search.yahoo.com/?fr2=inr");
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@id='ybar-sbq']")).sendKeys("pushpa: the rise");
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//b[text()='pushpa: the rise']/parent::span/ancestor::li")).click();
		
		
		Actions act = new Actions(driver);	
		
		Thread.sleep(5000);
		
		WebElement wiki = driver.findElement(By.xpath("//div[contains(@class,'d-ib p-abs t-0')]/child::div/following-sibling::span[@class='d-ib va-mid']/span[text()='Wikipedia']"));
		
		Thread.sleep(5000);
		
		act.scrollToElement(wiki).click(wiki).build().perform();
		

	}

}
