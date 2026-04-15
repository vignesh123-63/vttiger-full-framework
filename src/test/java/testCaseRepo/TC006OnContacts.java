package testCaseRepo;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import generic_utility.BASECLASS;
import pomclass.Vtigerhomepage;
import pomclass.contactspage;
import pomclass.createnewcontact;

@Listeners(generic_utility.Listnersimplementation.class)
public class TC006OnContacts extends BASECLASS {

	@Test(groups = { "system", "functional", "regression" })
	public void LE_003() throws Exception {
		Vtigerhomepage vt = new Vtigerhomepage(driver);
		vt.CLickingcontacts();
		contactspage cp = new contactspage(driver);
		cp.clickcreatecontact();
		createnewcontact cc = new createnewcontact(driver);
		String lname = eutil.getSingleDatafromexcel("Contacts", 7, 1);
		String title = eutil.getSingleDatafromexcel("Contacts", 7, 2);
		String email = eutil.getSingleDatafromexcel("Contacts", 7, 3);
		String city = eutil.getSingleDatafromexcel("Contacts", 7, 3);
		String state = eutil.getSingleDatafromexcel("Contacts", 7, 1);
		String country = eutil.getSingleDatafromexcel("Contacts", 7, 1);
		cc.newcontact(lname, title, email, state, city, country);
		sutil.WebpageScreenshot(driver, "Con_003");

	}

	@Test

	public void m1() {
		System.out.println("hii  vignesh method m1 is executed sucessfully");
	}

}
