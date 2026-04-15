package practice;

import java.io.FileInputStream;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class linkingDemoqaProperties {

	public static void main(String[] args) throws IOException, InterruptedException {
		FileInputStream fis = new FileInputStream("C:\\Users\\t.vignesh\\Desktop\\src\\qa.properties");
		Properties prop= new Properties();
		prop.load(fis);
		String url= prop.getProperty("url");
		System.out.println(url);
		String un=prop.getProperty("username");
		String Pa = prop.getProperty("password");
		String mail =prop.getProperty("email");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		driver.findElement(By.xpath("//input[@name='name']")).sendKeys(un);
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys(mail);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(Pa);
		driver.findElement(By.xpath("//button[text()='Register']")).click();
		Thread.sleep(2000);
		driver.quit();
		
		
		
		
		
		
		
		
		 

	}

}
