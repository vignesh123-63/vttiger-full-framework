package pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This class is used to store lead page elements
 *  @author vignesh
 * @version 2333
 */
public class leadspage {
	
	@FindBy(xpath="//img[@alt='Create Lead...']")private  WebElement createlead;
	
	public leadspage(WebDriver driver) {
		PageFactory.initElements(driver,this );
		
	}

	public WebElement getCreatelead() {
		return createlead;
	}
	
	/**
	 * This method is used to perform click create lead
	 */
	public void Clickcreatelead() {
		createlead.click();
	}

}
