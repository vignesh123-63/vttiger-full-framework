package pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This  class is used to store elements of contacts page
 * @author vignesh
 * @version 2333
 */
public class contactspage {
	@FindBy(xpath="//img[@alt='Create Contact...']") private WebElement createcontact;
	
	public contactspage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	 public WebElement getCreatecontact() {
		return createcontact;
	}


/**
 * this method is used to perform click on create contact
 */
	public	void clickcreatecontact() {
		createcontact.click();
	}
	

}
