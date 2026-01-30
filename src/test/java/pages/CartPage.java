package pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class CartPage {

    AndroidDriver driver;
    WebDriverWait wait;

    private By cartScreenTitle = By.xpath("//android.widget.TextView[@text='YOUR CART']");
    private By cartItemTitles = AppiumBy.accessibilityId("test-Item title");
    private By removeButtons = AppiumBy.accessibilityId("test-REMOVE");

    private By continueShoppingButton = By.xpath("//android.widget.TextView[@text='CONTINUE SHOPPING']");

    public CartPage(AndroidDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isCartScreenDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(cartScreenTitle)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getFirstCartItemName() {
        try {
            List<WebElement> items = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItemTitles)
            );
            return items.isEmpty() ? "" : items.get(0).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isProductPresentInCart(String expectedProductName) {
        try {
            List<WebElement> items = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItemTitles)
            );

            for (WebElement item : items) {
                if (item.getText().trim().equalsIgnoreCase(expectedProductName.trim())) {
                    return true;
                }
            }
            return false;

        } catch (Exception e) {
            return false;
        }
    }

    public int getCartItemCount() {
        try {
            return driver.findElements(cartItemTitles).size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void removeFirstItem() {
        try {
            List<WebElement> buttons = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(removeButtons)
            );

            if (!buttons.isEmpty()) {
                buttons.get(0).click();
            }
        } catch (Exception e) {
            System.out.println("Remove button not found");
        }
    }

    public boolean isCartEmpty() {
        return getCartItemCount() == 0;
    }

    public void clickContinueShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton)).click();
    }
}
