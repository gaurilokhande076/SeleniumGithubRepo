package XpathAxesTutorial;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CogmentoUrl {

	public static void main(String[] args) throws InterruptedException
	{
	
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://ui.cogmento.com/");
		
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("lokhandegauri899@gmail.com");
		
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Gauri1992");
	
		driver.findElement(By.xpath("//div[text()='Login']")).click();

		Actions act = new Actions(driver);
		
		Thread.sleep(3000);
		
		WebElement contacts = driver.findElement(By.xpath("//a[@href='/contacts']"));
		
		act.moveToElement(contacts).click(contacts).build().perform();
		
		driver.findElement(By.xpath("//button[text()='Create']/parent::a")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@name='last_name']")).sendKeys("Kulkarni");
		
		driver.findElement(By.xpath("//input[@name='middle_name']")).sendKeys("Vishwas");
		
		driver.findElement(By.xpath("//input[@name='first_name']")).sendKeys("Meena");
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@placeholder='Email address']")).sendKeys("abc@gmail.com");
		
		driver.findElement(By.xpath("//input[@placeholder='Personal email, Business, Alt...']")).sendKeys("omee@gmail.com");
		
		driver.findElement(By.xpath("//div[@name='company']/input")).sendKeys("TCS");
		WebElement add = driver.findElement(By.xpath("//span[text()='Add ']"));
		
		act.moveToElement(add).click(add).build().perform();
		
		driver.findElement(By.xpath("//label[text()='Access']/parent::div/descendant::button")).click();
		
		WebElement access = driver.findElement(By.xpath("//div[contains(text(),'access')]"));
		
		
		access.click();
		
		act.keyDown(Keys.ENTER).perform();
		
		driver.findElement(By.xpath("//label[text()='Category']/parent::div/descendant::div[text()='Select']")).click();
		
		WebElement category = driver.findElement(By.xpath("//div[@class='visible menu transition']/descendant::span[text()='Customer']"));
		
		act.moveToElement(category).click(category).build().perform();
		
		driver.findElement(By.xpath("//label[text()='Status']/parent::div/child::div")).click();
		
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//div[@name='supervisor']/input")).sendKeys("pqr");
		
		WebElement supervisor = driver.findElement(By.xpath("//div[@name='supervisor']/descendant::div/b"));
		
		act.moveToElement(supervisor).click().build().perform();
		
		Thread.sleep(3000);
		
		WebElement dnt = driver.findElement(By.xpath("//label[text()='Do not Text']/parent::div/descendant::input"));
		
		
		act.moveToElement(dnt).click().perform();
		
		/*****************************************************************************/
		
		Thread.sleep(3000);
		
		WebElement dnc = driver.findElement(By.xpath("//label[text()='Do not Call']/parent::div/descendant::input"));		
		
		act.moveToElement(dnc).click().build().perform();
		
		Thread.sleep(3000);
		
		WebElement dne = driver.findElement(By.xpath("//label[text()='Do not Email']/parent::div/descendant::input"));
		
		act.moveToElement(dne).click().build().perform();
		
		
		
		
		
		
		
		
		
		
		
	}

}
