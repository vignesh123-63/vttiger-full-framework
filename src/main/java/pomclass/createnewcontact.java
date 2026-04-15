package pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class createnewcontact {

	@FindBy(xpath="//input[@name='firstname']")private  WebElement firstname;
	@FindBy(xpath="//input[@name='lastname']")private  WebElement lastname;
	@FindBy(xpath="//input[@name='title']")private  WebElement title;
	@FindBy(xpath="//input[@name='department']")private  WebElement department;
	@FindBy(xpath="//input[@name='email']")private  WebElement email;
	@FindBy(xpath="//input[@name='mobile']")private  WebElement mobile;
	@FindBy(xpath="//input[@name='mailingcity']")private WebElement mcity;
	@FindBy(xpath="//input[@name='mailingstate']")private WebElement  mstate ;
	@FindBy(xpath="//input[@name='mailingcountry']")private  WebElement mcountry;
	@FindBy(xpath="(//input[@value='  Save  '])[2]")private  WebElement save;
	
	public createnewcontact(WebDriver driver) {
		PageFactory.initElements(driver, this);	
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getTitle() {
		return title;
	}

	public WebElement getDepartment() {
		return department;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getMobile() {
		return mobile;
	}

	public WebElement getMcity() {
		return mcity;
	}

	public WebElement getMstate() {
		return mstate;
	}

	public WebElement getMcountry() {
		return mcountry;
	}

	public WebElement getSave() {
		return save;
	}
	
	public void newcontact(String fname,String Lname, String Title ) {
		firstname.sendKeys(fname);
		lastname.sendKeys(Lname);
		title.sendKeys(Title);
		save.click();
	}
	public void newcontact(String Lname, String dept,String Email,String Mobile ) {
		lastname.sendKeys(Lname);
		department.sendKeys(dept);
		email.sendKeys(Email);
		mobile.sendKeys(Mobile);
		save.click();
	}
	public void newcontact(String Lname, String Title, String Email, String Mstate, String Mcity, String Mcountry) {
		
		lastname.sendKeys(Lname);
		title.sendKeys(Title);
		email.sendKeys(Email);
		mcity.sendKeys(Mcity);
		mstate.sendKeys(Mstate);
		mcountry.sendKeys(Mcountry);
		save.click();
	}
	
	
	
	
	
}
