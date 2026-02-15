package Tutorial1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {

	public static void main(String[] args) throws Exception {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.wikipedia.org/");
		
		String s = driver.getTitle();
		
		 System.out.println(s);
		 
		 Thread.sleep(5000);
		 
		 driver.navigate().to("https://www.facebook.com");
		 
		 Thread.sleep(5000);
		 
		 driver.navigate().back();
		 
		 Thread.sleep(5000);
		 
		 driver.navigate().forward();
		 
		 String n = driver.getTitle();
		 
		 System.out.println(n);
		 
		 driver.navigate().refresh();
		 
		 Thread.sleep(5000);
		 
		// driver.close();
		 
		 //Thread.sleep(5000);
		 
		 driver.quit();
		 
	}

}
