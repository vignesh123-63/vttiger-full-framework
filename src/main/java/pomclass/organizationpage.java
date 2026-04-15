package pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class organizationpage {
	
	@FindBy(xpath="//img[@alt='Create Organization...']") private WebElement createorg;
	


public organizationpage(WebDriver driver ) {
	PageFactory.initElements(driver, this);	
}



public WebElement getCreateorg() {
	return createorg;
}

public void clickingOncreateorg() {
	createorg.click();
}

 
}
