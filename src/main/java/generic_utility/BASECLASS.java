package generic_utility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import pomclass.VtigerLoginPage;
import pomclass.Vtigerhomepage;

public class BASECLASS {
	
	
	public Propertiesutility putil=new Propertiesutility();
	public Selniumutility sutil=new Selniumutility();
	public excelutility eutil=new excelutility();
	public WebDriver driver;
	public static WebDriver sdriver;
	
	@BeforeSuite(alwaysRun=true)
	public void BSconfig() {
		System.out.println("Creating db connection");
	}
	@Parameters("browser")
	@BeforeClass(alwaysRun=true)
	public void bcConfig(@Optional("chrome")String browser) throws IOException {
		if(browser.equals("chrome"))
			driver = new ChromeDriver();
		else if(browser.equals("edge"))
			driver = new EdgeDriver();
		else if(browser.equals("firefox"))
			driver = new FirefoxDriver();
		else
			driver = new ChromeDriver();
		sdriver=driver;
	sutil.maximizewindow(driver);
	sutil.implicitwait(driver, 10);
	}
	
	@BeforeMethod(alwaysRun=true)
	public void bfconfig() throws Exception {
		String URL=	putil.getDataFromProperties("url");
		String UN=	putil.getDataFromProperties("username");
		String PS=	putil.getDataFromProperties("password");
		sutil.Accessapplication(driver, URL);
		VtigerLoginPage vl= new VtigerLoginPage(driver);
		vl.loginoperation(UN, PS);	
	}
	@AfterMethod(alwaysRun=true)
	public void amconfig() {
		Vtigerhomepage vt=	new Vtigerhomepage(driver);
		vt.signout();
	}
	@AfterClass(alwaysRun=true)
	public void Acconfig() {
		sutil.quit(driver);
	}

}

	