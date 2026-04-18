package com.usermanagement.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

public class LoginPage {
	private WebDriver driver;
	final private By usntf=By.id("username");
	final private By pswtf=By.id("password");
	final private By loginBtn=By.id("button-login-submit");
	final private By createLink =By .id("link-login-to-register");
			final private By userManagementtext = By.id("heading-home");
			
			public LoginPage(WebDriver driver) {
				this.driver=driver;
			}
			public void checkCreateLink() {
				if(driver.findElement(createLink).isDisplayed()) {
					Reporter.log("Creste account link is Displayed",true);
				}
				else {
					Reporter.log("Create account link is not Displayed",true);
				}
			}
			public boolean checkusnTf() {
				return driver.findElement(usntf).isDisplayed();
			}
			public boolean checkpswTf() {
				return driver.findElement(pswtf).isDisplayed();
			}
			public boolean checkLoginBtn() {
				return driver.findElement(loginBtn).isDisplayed();
			}

}
