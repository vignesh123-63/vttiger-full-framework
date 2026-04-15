package practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softassertion {

	@Test
	public void Softassertion() {
		String expectedFood="biriyani";
		String actualFood=" Chicken Biriyani";
		System.out.println("soft assertion starts");
		SoftAssert s = new SoftAssert();
		s.assertEquals(actualFood, expectedFood, null);
		s.assertTrue( actualFood.contains(expectedFood));
		System.out.println("soft assertion ends");
		s.assertAll();
		
		
	}
		

	}


