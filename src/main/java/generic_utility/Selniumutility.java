package generic_utility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;
/**
 * This is a utility class which stores selenium functions.
 */
public class Selniumutility {
	
	/**
	 * this method is used to access web application
	 * @param driver
	 * @param url
	 */
	public void Accessapplication(WebDriver driver,String url) {
		driver.get(url);
	}

	/**
	 * This method is used to implicitely wait for an element.
	 * @param driver
	 * @param seconds
	 */
	public void implicitwait(WebDriver driver,int seconds ) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	}
	
	/**
	 * This method used for thread.sleep.
	 * 
	 * @param driver
	 * @param seconds
	 * @throws Exception
	 */
	public void threadsleep(int seconds) throws Exception
	
	{
		Thread.sleep(seconds);
	}
	
	/**
	 * This method is for explicit wait
	 * @param driver
	 * @param maxtime
	 * @param by
	 */
	public void expicitwait(WebDriver driver,int maxtime,By by) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(maxtime));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(by));	
	}
	
	/**
	 * This method is used to maximize the browser window.
	 * @param driver
	 */
	public void maximizewindow(WebDriver driver) {
		driver.manage().window().maximize();	
}
	
	/**
	 * This method is used to refresh the browser window
	 * @param driver
	 */
	public void refreshwindow(WebDriver driver) {
		driver.navigate().refresh();
	}
	/**
	 * This method is used to navigate to another url
	 * @param driver
	 * @param url
	 */
	public void navigatetootherURL(WebDriver driver,String url) {
		driver.navigate().to(url);
	}
	
	/**
	 * This method is used to close the browser 
	 * @param driver
	 */
	public void quit(WebDriver driver) {
		driver.quit();
	}
	
	/**
	 * This method is used to close the current window.
	 * @param driver
	 */
	public void close(WebDriver driver) {
		driver.close();
	}
	
   ////////////////mouse actions//////////
   /**
    * This method is for mouse scrolling operation
    * @param driver
    * @param element
    */
   public void scrollingoperation(WebDriver driver,WebElement element) {
	   Actions act= new Actions(driver);
	   act.scrollToElement(element).perform();;  
   }
   
   /**
    * This element is used to mouse hovering 
    * @param driver
    * @param element
    */
   public void mousehovering(WebDriver driver,WebElement element) {
	   Actions act= new Actions(driver);
	   act.moveToElement(element).perform();;  
   }
   
   /**
    * This method is used to double click the mouse
    * @param driver
    * @param element
    */
   public void doubleclick(WebDriver driver,WebElement element) {
	   Actions act= new Actions(driver);
	   act.doubleClick(element).perform();
   }
   
   /////////////Alerts////////////
   /**
    * this method is used to Accept the alert
    * @param driver
    */
   public void acceptalert(WebDriver driver) {
	   driver.switchTo().alert().accept();
   }
   
   /**
    * This method is used to dismiss the alert
    * @param driver
    */
   public void dismissalert(WebDriver driver) {
	   driver.switchTo().alert().dismiss();
   }
   
   ///////dropdowns///////
   /**
    * This method is used to select dropdown by value
    * @param dropdownele
    * @param value
    */
   public void selectoptionbyvalue(WebElement dropdownele,String value ) {
	   Select sel = new Select(dropdownele);
	   sel.selectByValue(value);   
   }
   /**
    * This method is used to select the dropdown by visibile text
    * @param dropdownele
    * @param text
    */
   public void Selectoptionbytext(WebElement dropdownele,String text) {
	   Select sel = new Select(dropdownele);
	   sel.selectByContainsVisibleText(text);    
   }
   
   /**
    * This method is used to select the dropdown by index
    * @param dropdownele
    * @param index
    */
   public void selectbyindex(WebElement dropdownele,int index) {
	   Select sel = new Select(dropdownele);
	   sel.selectByIndex(index);   
   }
   
   /**This Method is used to deselect the dropdown by value
    * 
    * @param dropdownele
    * @param value
    */
   public void deselectbyvalue(WebElement dropdownele,String value) {
	   Select sel = new Select(dropdownele);
	   sel.deselectByValue(value);   
   }
   
   /**
    * This method is used to deselect all
    * @param dropdownele
    */
   public void deslectAll(WebElement dropdownele) {
	   Select sel = new Select(dropdownele);
	   sel.deselectAll();
   }
   
   /////////////Frames//////////
   /**
    * This method is used to switch to frame by index
    * @param driver
    * @param frameindex
    */
   public void switchtoframebyindex(WebDriver driver,int frameindex) {
	   driver.switchTo().frame(frameindex);
   }
   
   /**
    * This method is used to switch frame by using name or id
    * @param driver
    * @param nameorid
    */
   public void switchtoframebynameorid(WebDriver driver,String nameorid) {
	   driver.switchTo().frame(nameorid);
   }
   /**
    * This method is used to switch to frame by using frame element
    * @param driver
    * @param frameele
    */
   public void switchtoframeusingele(WebDriver driver,WebElement frameele) {
	   driver.switchTo().frame(frameele);   
   }
   
   /**
    * This method is used to switch the current frame to the parent frame.
    * @param driver
    */
   public void Switchtoparentframe(WebDriver driver) {
	   driver.switchTo().parentFrame();
   }
   
   /**
    * This method is used to upload file using the file path
    * @param driver
    * @param ele
    * @param filelocation
    */
   public void fileupload(WebDriver driver,WebElement fileuploadEle,String filelocation) {
	  fileuploadEle.sendKeys(filelocation);
   }
   ///////////multiplewindows//////////
   /**
    * This method is used to switch the window control from one tab to another 
    * @param driver
    */
   public void switchtosecondtab(WebDriver driver) {
	  String pid =  driver.getWindowHandle();
	 Set<String> allids =driver.getWindowHandles();
	 for(String id:allids) {
		 if(id.equals(pid)) {
			 driver.switchTo().window(id);
		 }
	 }
   }
   
   /**
    * this method is used to take screenshot of the element.
    * @param driver
    * @param screenshotName
    * @return
 * @throws IOException 
    */
   public String WebpageScreenshot(WebDriver driver,String screenshotName) throws IOException {
	   TakesScreenshot ts= (TakesScreenshot)driver;
	 File src = ts.getScreenshotAs(OutputType.FILE);
	File dest = new File(".\\screenshots\\"+screenshotName+".png");
	   Files.copy(src, dest);
	   return dest.getAbsolutePath(); // used for listeners
   }
}

