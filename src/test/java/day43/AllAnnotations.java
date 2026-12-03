package day43;

import org.testng.annotations.*;

public class AllAnnotations {

	@BeforeSuite
	void bs() {
		System.out.println("before suite c3....");
	}

	@AfterSuite
	void as() {
		System.out.println("after suite c3....");
	}

	@BeforeTest
	void bt() {
		System.out.println("before test c1....");
	}

	@AfterTest
	void at() {
		System.out.println("after test c1....");
	}

	@BeforeClass
	void bc() {
		System.out.println("before class........");
	}

	@AfterClass
	void ac() {
		System.out.println("after class.....");
	}

	@BeforeMethod
	void bm() {
		System.out.println("before method........");
	}

	@AfterMethod
	void am() {
		System.out.println("after method.....");
	}

	@Test(priority = 1)
	void search() {
		System.out.println("search....");
	}

	@Test(priority = 2)
	void advancedsearch() {
		System.out.println("advanced search.........");
	}

}
