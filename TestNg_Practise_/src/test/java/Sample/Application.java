package Sample;

import org.testng.annotations.Test;

public class Application extends BeforeTest1{
	@Test
	public void loginTest1(){
		System.out.println("LoginTest1 is executed with @test method");
	}
	@Test
	public void loginTest2(){
		System.out.println("LoginTest2 is executed with @test method");
	}
//	//Priority
//	@Test(priority =0)
//	public void signup() {
//		System.out.println("Signup tescase");
//	}
//	@Test(priority =1)
//	public void login() {
//		System.out.println("Login tescase");
//	}
//	@Test(priority =2)
//	public void homepage() {
//		System.out.println("homepage tescase");
//	}
	
//	//Innovation count
//	
//	@Test(priority =0, invocationCount = 3)
//	public void signup() {
//		System.out.println("Signup tescase");
//	}
	
//	Enabled
//	
//	@Test(enabled = false)
//	public void homepage() {
//		System.out.println("homepage tescase");
//	}
	
//	Depends on methods
//	
//	@Test
//	public void signup() {
//		System.out.println("Signup tescase");
//	}
//	@Test(dependsOnMethods = "signup")
//	public void login() {
//		System.out.println("Login tescase");
//	}
//	@Test(dependsOnMethods = "Login")
//	public void homepage() {
//		System.out.println("homepage tescase");
//	}
//	
	
	
}

