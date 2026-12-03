package day44;

import org.testng.annotations.Test;

public class LoginClass {
	@Test(priority=1,groups= {"sanity"})
	void loginemail()
	{
		System.out.println("login by email");
	}
	
	@Test(priority=2,groups= {"sanity"})
	void loginfacebook()
	{
		System.out.println("login by facebook");
	}
	
	@Test(priority=3,groups= {"sanity"})
	void logintwitter()
	{
		System.out.println("login by twitter");
	}
}
