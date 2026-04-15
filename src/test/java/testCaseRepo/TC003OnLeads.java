package testCaseRepo;

import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic_utility.BASECLASS;
import pomclass.Vtigerhomepage;
import pomclass.createNewLead;
import pomclass.leadspage;
@Listeners(generic_utility.Listnersimplementation.class)

public class TC003OnLeads extends BASECLASS {
	
	@Test(groups= {"functional","system"})
	public void LE_003() throws Exception {
		Vtigerhomepage vt= new Vtigerhomepage(driver);
		vt.clickingleadsmenu();
		leadspage l=new leadspage(driver);
		l.Clickcreatelead();
		String lname=eutil.getSingleDatafromexcel("leads",7, 1);
		String company=eutil.getSingleDatafromexcel("leads",7, 2);
		String mobile=eutil.getSingleDatafromexcel("leads",7, 3);
		String email=eutil.getSingleDatafromexcel("leads",7, 4);
		String city=eutil.getSingleDatafromexcel("leads",7, 5);
		String state=eutil.getSingleDatafromexcel("leads",7, 6);
		String country=eutil.getSingleDatafromexcel("leads",7,7 );
//		Assert.fail();
		createNewLead newlead=new createNewLead(driver);
		newlead.createnewlead(lname, company, mobile, email, state, city, country);
		sutil.threadsleep(2000);
		sutil.WebpageScreenshot(driver, "LE_003");
	}

}
