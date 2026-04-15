package pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import generic_utility.Selniumutility;

public class createNewLead {
	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstname;
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastname;
	@FindBy(xpath="//input[@name='company']")
	private WebElement company;
	@FindBy(xpath="//input[@id='designation']")
	private	WebElement title;
	@FindBy(xpath="//select[@name='leadsource']")
	private	WebElement leadsource;
	@FindBy(xpath="//input[@id='noofemployees']")
	private	WebElement noofemployees;
	@FindBy(xpath="//input[@id='mobile']")
	private	WebElement mobile;
	@FindBy(xpath="//input[@id='email']")
	private	WebElement email;
	@FindBy(xpath="//input[@id='city']")
	private	WebElement city;
	@FindBy(xpath="//input[@id='state']")
	private	WebElement state;
	@FindBy(xpath="//input[@id='country']")
	private	WebElement country;
	@FindBy(xpath="(//input[@value='  Save  '])[2]")
	private WebElement save;
	
	
	public createNewLead(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public WebElement getFirstname() {
		return firstname;
	}


	public WebElement getLastname() {
		return lastname;
	}


	public WebElement getCompany() {
		return company;
	}


	public WebElement getTitle() {
		return title;
	}


	public WebElement getLeadsource() {
		return leadsource;
	}


	public WebElement getNoofemployees() {
		return noofemployees;
	}


	public WebElement getMobile() {
		return mobile;
	}


	public WebElement getEmail() {
		return email;
	}


	public WebElement getCity() {
		return city;
	}


	public WebElement getState() {
		return state;
	}


	public WebElement getCountry() {
		return country;
	}
	public WebElement getsave() {
		return save;
	}
	
	
	public void createnewlead(String fname,String Lname, String Company) {
		firstname.sendKeys(fname);
		lastname.sendKeys(Lname);
		company.sendKeys(Company);
		save.click();	
	}
	public void createnewlead(String Lname, String Company,String Title,String Value,String emp ) {
		lastname.sendKeys(Lname);
		company.sendKeys(Company);
		title.sendKeys(Title);
		Selniumutility sutil= new Selniumutility();
		sutil.selectoptionbyvalue(leadsource, Value);
		noofemployees.sendKeys(emp);
		save.click();	
	}
	
	public void createnewlead(String Lname, String Company, String Mobile, String Email, String State, String City, String Country) {
		lastname.sendKeys(Lname);
		company.sendKeys(Company);
		mobile.sendKeys(Mobile);
		email.sendKeys(Email);
		state.sendKeys(State);
		city.sendKeys(City);
		country.sendKeys(Country);
		save.click();
		
	}
	
	

	

}
