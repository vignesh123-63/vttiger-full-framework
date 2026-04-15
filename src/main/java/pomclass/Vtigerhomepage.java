package pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This class is used to store elements of home page
 *  @author vignesh
 * @version 2333
 */
public class Vtigerhomepage {
	@FindBy(xpath="//td[@class='tabUnSelected']/a[text()='Leads']")
	private WebElement leadsmenu;
	
	@FindBy(xpath="//td[@class='tabUnSelected']/a[text()='Contacts']")
	private	WebElement contactsmenu;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsmenu;
	
	@FindBy(xpath="//a[@href=[index.php?module=Accounts&action=index']")
	private WebElement organizationmenu;
	
	@FindBy(xpath="//a[text()='Sign Out']") private WebElement signout;
	
	
	public Vtigerhomepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public WebElement getLeadsmenu() {
		return leadsmenu;
	}


	public WebElement getContactsmenu() {
		return contactsmenu;
	}


	public WebElement getAccountsmenu() {
		return accountsmenu;
	}


	public WebElement getSignout() {
		return signout;
	}
	
	public WebElement getorganizationmenu() {
		return organizationmenu;
	}
	
	
	/////initlizing ////
	/**
	 * This method is used to click leads menu
	 */
 public void clickingleadsmenu() {
	 leadsmenu.click();
	 
 }
 
 /**
  * This method is used to click contacts menu
  */
 public void CLickingcontacts() {
	 contactsmenu.click();
 }
 
 public void organizationmenu() {
	 organizationmenu.click();
 }
 
 /**
  * This menu is used to perform signout operation
  */
 public void signout()
 {
	 accountsmenu.click();
	 signout.click();
 }
	
	
	
	
	

}
