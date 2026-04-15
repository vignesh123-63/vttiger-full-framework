package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic_utility.BASECLASS;
import pomclass.Vtigerhomepage;
import pomclass.contactspage;
import pomclass.createnewcontact;

@Listeners(generic_utility.Listnersimplementation.class)
public class Tc004OnContactsTest extends BASECLASS {

	@Test(groups = { "regression" })
	public void Con_001() throws EncryptedDocumentException, IOException {
		Vtigerhomepage vt = new Vtigerhomepage(driver);
		vt.CLickingcontacts();
		contactspage cp = new contactspage(driver);
		cp.clickcreatecontact();
//		Assert.fail();
		createnewcontact cc = new createnewcontact(driver);
		String fname = eutil.getSingleDatafromexcel("Contacts", 1, 1);
		String lname = eutil.getSingleDatafromexcel("Contacts", 1, 2);
		String title = eutil.getSingleDatafromexcel("Contacts", 1, 3);
		cc.newcontact(fname, lname, title);
		sutil.WebpageScreenshot(driver, "Con_001");
	}

}
