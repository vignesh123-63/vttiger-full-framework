package testCaseRepo;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic_utility.BASECLASS;
import pomclass.Vtigerhomepage;
import pomclass.contactspage;
import pomclass.createnewcontact;

@Listeners(generic_utility.Listnersimplementation.class)

public class Tc005OnContacts extends BASECLASS {
	@Test(groups = { "system", "functional", "regression" })
	public void Con_002() throws Exception {
		Vtigerhomepage vt = new Vtigerhomepage(driver);
		vt.CLickingcontacts();
		contactspage cp = new contactspage(driver);
		cp.clickcreatecontact();

		createnewcontact cc = new createnewcontact(driver);
		String lname = eutil.getSingleDatafromexcel("Contacts", 4, 1);
		String department = eutil.getSingleDatafromexcel("Contacts", 4, 2);
		sutil.threadsleep(2000);
		String email = eutil.getSingleDatafromexcel("Contacts", 4, 3);
		sutil.threadsleep(2000);

		String mobile = eutil.getSingleDatafromexcel("Contacts", 4, 3);
		cc.newcontact(lname, department, email, mobile);
		sutil.WebpageScreenshot(driver, "Con_002");
	}

}
