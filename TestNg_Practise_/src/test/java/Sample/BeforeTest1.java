package Sample;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BeforeTest1 {
	@BeforeSuite
	public void launchDB(){
		System.out.println("Database is Launched ----@Beforesuite");	
}
	@AfterSuite
	public void terminateDB(){
		System.out.println("Database is Terminated ----@Aftersuite");	
}
	@BeforeTest
	public void CreateTestDataa(){
		System.out.println("TestData is Created ----@Beforetest");	
}
	@AfterTest
	public void TerminateTestData(){
		System.out.println("Testdata is Terminated ----@Aftertest");	
}
	@BeforeClass
	public void ConfigureBrowserOptions(){
		System.out.println("ConfigureBrowserOptions ----@BeforeClass");	
}
	public void TerminateBrowserOptions(){
		System.out.println("TerminateBrowserOptions ----@AfterClass");	
}
	@BeforeMethod
	public void m1(){
		System.out.println("Execution before ----@Beforemethod");	
	}
	@AfterMethod
	public void m2(){
		System.out.println("Execution after ----@Aftermethod");	
}
}
