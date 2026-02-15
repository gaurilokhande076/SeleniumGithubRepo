package Tutorial3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment1 {

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demo.automationtesting.in/Register.html\r\n"
				+ "");
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@ng-model='FirstName']")).sendKeys("Gauri");
		
		driver.findElement(By.xpath("//input[@ng-model='LastName']")).sendKeys("Lokhande");
		
		driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Hadapsar Gaon ,Pune-411028");
		
		driver.findElement(By.xpath("//input[@ng-model='EmailAdress']")).sendKeys("lokhandegauri@gmail.com");
		
		driver.findElement(By.xpath("//input[@ng-model='Phone']")).sendKeys("1234567890");
		
/**************************Gender****************************************/		
		
		driver.findElement(By.xpath("//input[@value='FeMale']")).click();
		
/*********************Hobbies********************************/		
		
		driver.findElement(By.id("checkbox1")).click();
		
		driver.findElement(By.id("checkbox2")).click();
		
		driver.findElement(By.id("checkbox3")).click();
		
/*********************** Skills************************/
		
		// Select dropDown
		
		WebElement wb = driver.findElement(By.id("Skills"));
		
		// Create Select Class Object
		
		Select s = new Select(wb);
		
		s.selectByVisibleText("Java");
		
/*********************** Year Drop down************************/
		
		WebElement wb1 = driver.findElement(By.cssSelector("#yearbox"));
		
		// Create Select Class
		
		Select s1 = new Select(wb1);
		
		s1.selectByValue("1992");
		
		
		
/*********************** Month DropDown**********************/
		
		
		WebElement wb2 = driver.findElement(By.xpath("//select[@ng-model='monthbox']"));
		
		// Create Select Class
		
		Select s2 = new Select(wb2);
		
		s2.selectByIndex(9);
		
/********************* date Drop down**************************/
		
		WebElement wb3 = driver.findElement(By.cssSelector("#daybox"));
		
		// Create select Class
		
		Select s3 = new Select(wb3);
		
		s3.selectByIndex(11);
		
/************************* Password *************************/
		
		driver.findElement(By.cssSelector("#firstpassword")).sendKeys("123456789");
		
		driver.findElement(By.cssSelector("#secondpassword")).sendKeys("123456789");
		
/*********** Submit ***************************/
		
		driver.findElement(By.cssSelector("#submitbtn")).click();
		
		
		
		
		
		
		

		

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	/*driver.get("https://www.saucedemo.com/inventory.html\r\n"
			+ "");
	
	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	
	driver.findElement(By.id("password")).sendKeys("secret_sauce");
	
	driver.findElement(By.id("login-button")).click();
	
	driver.findElement(by.)
	//standard_user
	//secret_sauce*/
		
	}

}
