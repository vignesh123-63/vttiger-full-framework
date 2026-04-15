package practice;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.Propertiesutility;
import generic_utility.Selniumutility;

public class pompractice {
	
	@FindBy(name="user_name")
	static
	WebElement usernametf;
	
	public pompractice(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public static void main(String[] args) throws Exception {
		Selniumutility sutil=new Selniumutility();
		Propertiesutility putil=new Propertiesutility();
		WebDriver driver = new ChromeDriver();
		sutil.maximizewindow(driver);
		String URL = putil.getDataFromProperties("url");
		sutil.Accessapplication(driver, URL);
		String UN= putil.getDataFromProperties("username");
		String pwd = putil.getDataFromProperties("password");
		//WebElement admin=driver.findElement(By.xpath("//input[@type='text']"));
//		pompractice p = new pompractice(driver);
//		p.usernametf.sendKeys(UN);
//		//sutil.threadsleep(driver, 2000);
//		sutil.refreshwindow(driver);
//		//sutil.threadsleep(driver, 2000);
//		//driver.findElement(By.xpath("//input[@type='text']"))
//		p.usernametf.sendKeys(UN);
//	    sutil.quit(driver);
		
		
	    
		
		

	}

}
