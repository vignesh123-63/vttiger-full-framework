package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic_utility.BASECLASS;
import pomclass.Vtigerhomepage;
import pomclass.createNewLead;
import pomclass.leadspage;
@Listeners(generic_utility.Listnersimplementation.class)
public class Tc002OnLeads extends BASECLASS {
	
	@Test(groups= {"functional"})	
	public void LE_002() throws EncryptedDocumentException, IOException {
		Vtigerhomepage vt= new Vtigerhomepage(driver);
		vt.clickingleadsmenu();
		leadspage l=new leadspage(driver);
		l.Clickcreatelead();
		//Assert.fail();
		String lname=eutil.getSingleDatafromexcel("leads",4, 1);
		String company=eutil.getSingleDatafromexcel("leads",4, 2);
		String title=eutil.getSingleDatafromexcel("leads",4, 3);
		String leadsource=eutil.getSingleDatafromexcel("leads",4, 4);
		String nofemp=eutil.getSingleDatafromexcel("leads",4, 5);
		createNewLead newlead=new createNewLead(driver);
		newlead.createnewlead(lname, company, title, leadsource, nofemp);
		sutil.WebpageScreenshot(driver, "LE_002");
		
	}

}
