package day44;

import org.testng.annotations.Test;

public class SignupClass {
	
	@Test(priority=1,groups= {"regression"})
	void signupemail()
	{
		System.out.println("signup by email");
	}
	
	@Test(priority=2,groups= {"regression"})
	void signupfacebook()
	{
		System.out.println("signup by facebook");
	}
	
	@Test(priority=3,groups= {"regression"})
	void signuptwitter()
	{
		System.out.println("signup by twitter");
	}
}
