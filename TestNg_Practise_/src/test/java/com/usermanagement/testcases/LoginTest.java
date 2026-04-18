package com.usermanagement.testcases;

import org.testng.Assert;


import org.testng.Reporter;
import org.testng.annotations.Test;

import com.usermanagement.base.BaseTest;

public class LoginTest extends BaseTest{
	
	@Test
	public void validLogin() {
		loginpg.checkCreateLink();
		boolean checkusnTf = loginpg.checkusnTf();
		Assert.assertTrue(checkusnTf);
		Reporter.log("checkusnTf is pass",true);
		boolean checkpswTf = loginpg.checkpswTf();
		Assert.assertTrue(checkpswTf);
		Reporter.log("checkpswTf is pass",true);
		boolean checkLoginBtn = loginpg.checkLoginBtn();
		Assert.assertTrue(checkLoginBtn);
		Reporter.log("checkLoginBtn is pass",true);
	}

}
