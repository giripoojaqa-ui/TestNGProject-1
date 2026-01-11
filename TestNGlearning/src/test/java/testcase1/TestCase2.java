package testcase1;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestCase2 {
	@Test()
	public void login() {
		System.out.println("Execute the Login ");
		
	}
	@Test()
	public void doUserReg() {
		System.out.println("Execute the User Registration");
	}
	 @BeforeMethod()
	public void lauchBrowser() {
		System.out.println("Lauch the Browser");
	}

}
