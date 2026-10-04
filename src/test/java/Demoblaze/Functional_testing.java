package Demoblaze;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.*;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
// or -- import org.openqa.selenium.*; 


public class Functional_testing {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.id("login2")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("loginusername")).sendKeys("Beginner");
		driver.findElement(By.id("loginpassword")).sendKeys("2005@");
		driver.findElement(By.xpath("//button[@class='btn btn-primary' and text()='Log in']")).click();
		System.out.println("Login Successful ");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@id='itemc' and text() = 'Laptops' and @class='list-group-item']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class='hrefch' and text()='MacBook Pro']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Add to cart']")).click();
		
		driver.findElement(By.xpath("//a[@class='nav-link' and text()='Cart']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//td[text()='MacBook Pro']")));

		System.out.println("Cart Verification Successful - MacBook Pro is present");
		System.out.println("Product Added to Cart Successfully ");
		
		wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[text()='Place Order']"))).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.id("name")));

		
		driver.findElement(By.id("name")).sendKeys("Shanmathi S");
		driver.findElement(By.id("country")).sendKeys("India");
		driver.findElement(By.id("city")).sendKeys("Salem");
		driver.findElement(By.id("card")).sendKeys("4111111111111111");
		driver.findElement(By.id("month")).sendKeys("09");
		driver.findElement(By.id("year")).sendKeys("2026");
		driver.findElement(By.xpath("//button[@class='btn btn-primary' and text()='Purchase']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@class='confirm btn btn-lg btn-primary' and text()='OK']")).click();
		System.out.print("Product Purchased Successfully");
		driver.findElement(By.xpath("//button[@class='btn btn-secondary' and @type='button' and text()='Close']")).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.id("logout2"))).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login2")));

		System.out.println("Logged Out Successfully");
		Thread.sleep(3000);
		
		driver.quit();

	}

}
