package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import generic_utility.Propertiesutility;
import generic_utility.Selniumutility;
import generic_utility.excelutility;
import pomclass.VtigerLoginPage;
import pomclass.Vtigerhomepage;
import pomclass.contactspage;
import pomclass.createNewLead;
import pomclass.createnewcontact;
import pomclass.leadspage;

public class vtigerloginusingpom {

	public static void main(String[] args) throws Exception {
		Propertiesutility putil = 	new Propertiesutility();
		Selniumutility sutil = new Selniumutility();
		WebDriver driver = new ChromeDriver();
		Vtigerhomepage vp= new Vtigerhomepage(driver);
		leadspage l=new leadspage(driver);
		contactspage cp=new contactspage(driver);
		createNewLead cl= new createNewLead(driver);
		createnewcontact cc=new createnewcontact(driver);
		 VtigerLoginPage lp = new VtigerLoginPage(driver);
		 String URL = putil.getDataFromProperties("url");
		 String UN=	putil.getDataFromProperties("username");
		 String pwd=putil.getDataFromProperties("password");
		 sutil.maximizewindow(driver);
		 sutil.implicitwait(driver, 5);
		 sutil.Accessapplication(driver, URL);
		lp.loginoperation(UN, pwd);
	//	vp.clickingleadsmenu();
		//l.Clickcreatelead();
		vp.CLickingcontacts();
		cp.clickcreatecontact();
		
		excelutility el= new excelutility();
//	String fname=el.getSingleDatafromexcel("leads", 1, 1);
//		String lname =el.getSingleDatafromexcel("leads", 4, 1);
//		String Company =el.getSingleDatafromexcel("leads", 1, 3);
//		cl.createnewlead(fname, lname, Company);
		String fname=el.getSingleDatafromexcel("Contacts", 1, 1);
		String Lname =el.getSingleDatafromexcel("Contacts", 1, 2);
		String Title =el.getSingleDatafromexcel("Contacts", 1, 3);
		cc.newcontact(fname, Lname, Title);
		sutil.WebpageScreenshot(driver,"image3");
		sutil.threadsleep( 2000);
		vp.signout();
		sutil.refreshwindow(driver);
		sutil.threadsleep( 2000);
		sutil.quit(driver);
	
	
	
	
	
		
		

	}

}
