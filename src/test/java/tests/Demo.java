package tests;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
 
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
 
public class Demo {
	
	@Test
	public void launchApp() throws MalformedURLException, URISyntaxException
	{
		UiAutomator2Options options=new UiAutomator2Options();
		
		options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Medium Phone");
 
        options.setApp("C:\\Users\\user\\eclipse-workspace\\TestApp\\src\\test\\resources\\Utilities\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");
 
        options.setAppWaitActivity("*");
        options.setNoReset(true);
		
        //Launching the APP
		AndroidDriver driver=new AndroidDriver(new URI("http://10.0.102.17:4723/").toURL(), options);
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	/*	WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		//driver.installApp(null)
		
		//click on the standard user to directly get the username and password
		WebElement user_pass=driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"standard_user\")"));
		
		mywait.until(ExpectedConditions.visibilityOf(user_pass));
		
		user_pass.click();
		
		//clickonLoginbtn
		
		WebElement loginbtn=driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"test-LOGIN\")"));
		loginbtn.click();
		
		System.out.println("Tapped on standard user successfully");
		*/
	}
}
 