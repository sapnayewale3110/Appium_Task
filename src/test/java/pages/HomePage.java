package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class HomePage {

    AndroidDriver driver;
    WebDriverWait wait;

    private By homeScreen = By.xpath("//android.widget.TextView[@text='PRODUCTS']");

    private By productTitles = AppiumBy.accessibilityId("test-Item title");

    private By cartButton = AppiumBy.accessibilityId("test-Cart");

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isHomeScreenDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(homeScreen))
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    
   
    public void clickOnProduct() {
        wait.until(driver -> !driver.findElements(productTitles).isEmpty());

        driver.findElements(productTitles).get(0).click();
    }

   
    public void goToCart() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(cartButton)).click();
        } catch (Exception e) {
            System.out.println("Cart button not clickable from HomePage");
        }
    }

    // -------------------
    public int getProductCount() {
        try {
            List<?> products = driver.findElements(productTitles);
            return products.size();
        } catch (Exception e) {
            return 0;
        }
    }
}
