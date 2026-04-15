package pomclass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class createneworg {
	
	@FindBy(name="accountname") private WebElement orgname;
	@FindBy(xpath="//input[@name='website']") private WebElement website;
	@FindBy(xpath="//input[@name='employees']") private WebElement  noofemp;
	@FindBy(xpath="//input[@name='email2']") private WebElement oemail;
	@FindBy(xpath="//select[@name='industry']") private WebElement industry;
	@FindBy(xpath="//select[@name='accounttype']") private WebElement type;
	@FindBy(xpath="//input[@name='emailoptout']") private WebElement opt;
	@FindBy(xpath="(//input[@type='radio'])[1]") private WebElement  select;

	
	
	
	
	

}
