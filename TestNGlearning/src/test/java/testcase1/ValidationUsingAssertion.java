package testcase1;

import org.testng.annotations.Test;
import org.testng.Assert;

public class ValidationUsingAssertion {

	@Test
	public void validateTitle() {
		String actualtitle = "gmail";
		String expectedtitle = "gmail";
		Assert.assertEquals(actualtitle, expectedtitle);
		
		//isElementPrent("xpath")
		Assert.assertEquals(false, "Element not found");
		
		
		
		
	}
	
	
}
