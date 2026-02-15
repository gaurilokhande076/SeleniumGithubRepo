package Tutorial5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {

	public static void main(String[] args) throws Exception 
	{
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/automation-practice-form");
		
		driver.manage().window().maximize();
		
		/************ first name *************************/
		
		WebElement wb = driver.findElement(By.cssSelector("#firstName"));
		
		boolean b = wb.isDisplayed();
		
		System.out.println(b);
		
		boolean b1 = wb.isEnabled();
		
		System.out.println(b1);
		
		wb.sendKeys("Vaishnavi");
		
		String wb1 = wb.getAttribute("value");
		
		System.out.println(wb1);
		
		/************ Last name *************************/
		
		WebElement lb = driver.findElement(By.cssSelector("#lastName"));
		
		boolean d = lb.isDisplayed();
		System.out.println(d);
		
		boolean d1 = lb.isEnabled();
		System.out.println(d1);
		
		lb.sendKeys("Kate");
		
		String l = lb.getAttribute("value");
		System.out.println(l);
		
		Thread.sleep(7000);
		/**************** Radio Button *********************/
		
		
		driver.findElement(By.xpath("//input[@id='gender-radio-3']")).click();
		
		Thread.sleep(7000);
		
		/*boolean e = eb.isDisplayed();
		System.out.println(e);
		
		boolean e1 = eb.isEnabled();
		System.out.println(e1);*/
		
		/*Thread.sleep(5000);
		
		boolean e2 = eb.isSelected();
		System.out.println(e2);*/
		
		
		driver.findElement(By.cssSelector("#hobbies-checkbox-1")).click();
		
		
		
		
		
		
		
	}

}
