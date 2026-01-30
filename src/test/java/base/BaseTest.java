package base;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseTest {

    protected AndroidDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void setup() throws MalformedURLException, URISyntaxException {
    	File app = new File("C:\\Users\\user\\eclipse-workspace\\TestApp\\src\\test\\resources\\Utilities\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");


       /*File app = new File(System.getProperty("user.dir") +
                "C:\\Users\\user\\eclipse-workspace\\TestApp\\src\\test\\resources\\app\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");
                */
        if (!app.exists()) {
            throw new RuntimeException("APK file not found at: " + app.getAbsolutePath());
        }

        UiAutomator2Options options=new UiAutomator2Options();
        
        
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Medium Phone");
 
        options.setApp("C:\\Users\\user\\eclipse-workspace\\TestApp\\src\\test\\resources\\app\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");
 
        options.setAppWaitActivity("*");
        options.setNoReset(true);
 

        driver = new AndroidDriver(
                new URI("http://10.0.102.14:4723/").toURL(), options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        System.out.println("App launched successfully");
    }

    //@AfterMethod
   public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        System.out.println("Driver quit");
    }
    
}
