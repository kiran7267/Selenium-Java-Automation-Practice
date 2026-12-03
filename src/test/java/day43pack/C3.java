package day43pack;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class C3 {
	
	@Test
	void xyz()
	{
		System.out.println("xyz c3........");
	}
	
	@BeforeSuite
	void bs()
	{
		System.out.println("before suite c3....");
	}

	
	@AfterSuite
	void as()
	{
		System.out.println("after suite c3....");
	}

}
