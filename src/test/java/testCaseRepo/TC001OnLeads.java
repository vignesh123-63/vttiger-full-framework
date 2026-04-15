package testCaseRepo;



import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic_utility.BASECLASS;
import pomclass.Vtigerhomepage;
import pomclass.createNewLead;
import pomclass.leadspage;
@Listeners(generic_utility.Listnersimplementation.class)

public class TC001OnLeads extends BASECLASS {
	int i =1;
	@Test(groups={"system","regression"},retryAnalyzer = generic_utility.Retryanalyizerimplementation.class)
	public void LE_001() throws Exception {
		Vtigerhomepage vt=	new Vtigerhomepage(driver);
		vt.clickingleadsmenu();
		leadspage lead=new leadspage(driver);
		lead.Clickcreatelead();
//		if(i<=3);
//		{
//		Assert.fail();
//		}
	String fname=eutil.getSingleDatafromexcel("leads",1, 1);
	String lname=eutil.getSingleDatafromexcel("leads", 1, 2);
	String company=eutil.getSingleDatafromexcel("leads", 1, 3);
		createNewLead newlead=new createNewLead(driver);
		newlead.createnewlead(fname, lname, company);
	
		sutil.WebpageScreenshot(driver,"LE_001");
		sutil.threadsleep(2000);
	}
}
		