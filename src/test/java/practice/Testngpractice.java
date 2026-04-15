package practice;

import org.testng.annotations.Ignore;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(generic_utility.Listnersimplementation.class)
public class Testngpractice {

	@Test(priority=5)
	public void vigneshwakes()
	{
		System.out.println("goodmorning vignesh");
	}
	
	@Test(priority=2,dependsOnMethods= {"vigneshwakes","vigneshchats"})
	public void vignesheats() {
		System.out.println("vignesh eats biriyani");
	}
	
	@Test (priority=3)
	public void vigneshmakesreels() {
		System.out.println("aahaaafaahaa");
	}
	
	@Ignore
	@Test(priority=4/*,enabled=false*/)
	public void vigneshsleeps() {
		System.out.println("goodnight vignesh");	
	}
	
	@Test(priority=-2)
	public void vigneshchats() {
		System.out.println("I love u");
	}
}
