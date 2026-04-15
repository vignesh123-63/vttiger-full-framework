package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
	
	@Test
	public void strictlevelcomparison() {
		String expectedName="Ramu";
		String actualName="Ramu";
		System.out.println("assertion startes");
		Assert.assertEquals(actualName, expectedName);
		Assert.assertEquals(actualName.equals(expectedName), true);
		System.out.println("hard assertion mid");
		Assert.assertFalse(actualName.equals(expectedName));
		Assert.assertTrue(actualName.equals(expectedName));
		System.out.println("hard Assertion end");
	}

}
