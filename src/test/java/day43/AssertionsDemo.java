package day43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {
	
	@Test
	void testTitle()
	{
		String exp_title="Automation Testing Practice";
		String act_title="Automation Testing ";
		
//		if(exp_title.equals(act_title))
//		{
//			System.out.println("pass");
//		}
//		else
//		{
//			System.out.println("fail");
//		}
		
		Assert.assertEquals(exp_title, act_title);
	}

}
