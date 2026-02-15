package Tutorial3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment2 {

	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/inventory.html");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		
		driver.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
		
		driver.findElement(By.cssSelector("#login-button")).click();
		
/***************** Add to cart product ***************/
		
		driver.findElement(By.cssSelector("#add-to-cart-sauce-labs-backpack")).click();
		
		driver.findElement(By.cssSelector("#add-to-cart-sauce-labs-bike-light")).click();
		
		driver.findElement(By.cssSelector("#add-to-cart-sauce-labs-bolt-t-shirt")).click();
		
		driver.findElement(By.id("add-to-cart-test.allthethings()-t-shirt-(red)")).click();
		
		
		Thread.sleep(5000);
		
/*********** Select DropDown ****************************/
		
		WebElement wb = driver.findElement(By.cssSelector(".product_sort_container"));
		
		// create select class
		
		Select s = new Select(wb);
		
		s.selectByValue("hilo");
		
		Thread.sleep(5000);
/************* click on cart*******/
		
		driver.findElement(By.cssSelector(".shopping_cart_link")).click();
		
/********************* Click on Checkout ****************/
		
		driver.findElement(By.cssSelector("#checkout")).click();
		
/*************** click on firstname,lastname and zipcode ***************/
		
		driver.findElement(By.cssSelector("#first-name")).sendKeys("Priti");
		
		driver.findElement(By.cssSelector("#last-name")).sendKeys("Joshi");
		
		driver.findElement(By.cssSelector("#postal-code")).sendKeys("12535");
		
		Thread.sleep(5000);
		
/************* Click on continue ************************/
		
		driver.findElement(By.cssSelector("#continue")).click();
		
		Thread.sleep(5000);
		
/********** click on finish *******************/
		
		driver.findElement(By.cssSelector("#finish")).click();
		
		
		
		

		
		
		
		
		
		
		
		

	}

}
