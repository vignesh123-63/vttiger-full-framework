package practice;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import generic_utility.Propertiesutility;

public class linking_properties_file {

	public static void main(String[] args) throws IOException, InterruptedException   {
		//FileInputStream fis = new FileInputStream("C:\\Users\\t.vignesh\\Desktop\\src\\testdata.properties");
		//Properties prop = new Properties();
		//prop.load(fis);
		 //String URL= prop.getProperty("url");
		 //String UN = prop.getProperty("username"); 
		 //String Pas=prop.getProperty("password");
		Propertiesutility putil = new Propertiesutility();
		String URL = putil.getDataFromProperties("url");
		String UN= putil.getDataFromProperties("username");
		String Pas= putil.getDataFromProperties("password");
		 System.out.println(URL);
		 System.out.println(UN);
		 System.out.println(Pas); 
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys(UN);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(Pas);
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(4000);
		driver.quit();
		
		
		
		
		
		
		

	}

}
