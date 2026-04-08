package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicScript {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
		
		driver.get("https://admin-demo.nopcommerce.com/");
		
		String title = driver.getTitle();
		
		System.out.println("Title is " + title);
		
		WebElement emailBox = driver.findElement(By.id("Email"));
		
		emailBox.clear();
		emailBox.sendKeys("admin@yourstore.com");
		
		WebElement passwordBox = driver.findElement(By.id("Password"));
		passwordBox.clear();
		passwordBox.sendKeys("admin");
		
		driver.findElement(By.xpath("//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/form/div[3]/button")).click();
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(By.xpath("//*[@id=\"AOzYg6\"]/div/label/input")).click();
		
	
		
		

	}

}
