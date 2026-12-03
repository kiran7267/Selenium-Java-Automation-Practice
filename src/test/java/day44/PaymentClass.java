package day44;

import org.testng.annotations.Test;

public class PaymentClass {
	
	@Test(priority=1,groups= {"sanity","regression","functional"})
	void paymentcard()
	{
		System.out.println("payment by card");
	}
	
	@Test(priority=2,groups= {"sanity","regression","functional"})
	void paymentcash()
	{
		System.out.println("payment by cash");
	}
	
	@Test(priority=3,groups= {"sanity","regression","functional"})
	void paymentonline()
	{
		System.out.println("payment by online");
	}
}
