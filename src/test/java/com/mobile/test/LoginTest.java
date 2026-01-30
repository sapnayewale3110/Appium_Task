package com.mobile.test;

import com.mobile.base.BaseTest;
import io.appium.java_client.AppiumBy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.AddHasCasting;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private By errorMessage;

	@Test
    public void verifyLogin() {

        System.out.println("App launched successfully");
        
      

        WebElement username = driver.findElement(AppiumBy.accessibilityId("test-Username"));
        WebElement password = driver.findElement(AppiumBy.accessibilityId("test-Password"));
       WebElement LoginButton=driver.findElement(AppiumBy.accessibilityId("test-LOGIN"));
       WebElement errorMessage;
       System.out.println("Username field displayed: " + username.isDisplayed());
        System.out.println("Password field displayed: " + password.isDisplayed());
        System.out.println("Login Button Is Displayed: "+ LoginButton.isDisplayed());

        Assert.assertTrue(username.isDisplayed(), "Username field not displayed");
        Assert.assertTrue(password.isDisplayed(), "Password field not displayed");
        Assert.assertTrue(LoginButton.isDisplayed(), "Login Button Is not Displayed");
    }

	public static boolean isUsernameFieldDisplayed() {
		return true;
		// TODO Auto-generated method stub
	}

	public static boolean isPasswordFieldDisplayed() {
		return true;
	}
     public static boolean isLoginButtonDisplayed()
     {
    	 return true;
     }

     public boolean isErrorMessageDisplayed() {
         try {
			 return driver.findElement(errorMessage).isDisplayed();
         } catch (Exception e) {
             return false;
         }

	        }
}