package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class ProductsPage {

    AndroidDriver driver;
    WebDriverWait wait;

    private By productDetailScreen = By.xpath("//android.widget.TextView[@text='BACK TO PRODUCTS']");
    private By productName = By.xpath("//android.widget.TextView[@text='Sauce Labs Backpack']");
    private By productPrice = By.xpath("//android.widget.TextView[@content-desc='test-Price']");
    private By addToCartButton = By.xpath("//android.widget.TextView[@text='ADD TO CART']");
    private By removeButton = By.xpath("//android.view.ViewGroup[@content-desc='test-REMOVE']");
    private By cartIcon = By.xpath("(//android.widget.ImageView[@index='0'])[3]");
    private By cartBadge = AppiumBy.accessibilityId("test-Cart badge");
    private By productTitles = AppiumBy.accessibilityId("test-Item title");
    private By productTitles1 = By.xpath("//android.widget.TextView[@text='Sauce Labs Onesie']");

    private By menuButton = By.xpath("(//android.widget.ImageView[@index='0'])[2]");
    private By logoutButton = By.xpath("//android.widget.TextView[@text='LOGOUT']");
    private By loginButton = AppiumBy.accessibilityId("test-LOGIN");
    private By continshopping = AppiumBy.accessibilityId("test-CONTINUE SHOPPING");

    public ProductsPage(AndroidDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isProductDetailScreenDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(productDetailScreen)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText().trim();
    }

    public String getProductPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText().trim();
    }

    public void addProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}
    }

    public boolean isProductAddedToCart() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(removeButton)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickCartIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public boolean isCartBadgeDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void continueclick() {
        wait.until(ExpectedConditions.elementToBeClickable(continshopping)).click();
    }

    public void scrollDownProducts(int times) {
        for (int i = 0; i < times; i++) {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
            ));
            try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        }
    }

    public boolean scrollDownProductsAndValidate(int times) {
        List<String> titlesBefore = driver.findElements(productTitles1).stream()
                .map(e -> e.getText().trim())
                .toList();

        scrollDownProducts(times);

        List<String> titlesAfter = driver.findElements(productTitles1).stream()
                .map(e -> e.getText().trim())
                .toList();

        boolean scrollWorked = !titlesBefore.equals(titlesAfter);
        System.out.println("Scroll validation: " + (scrollWorked ? "SUCCESS" : "FAILED"));
        return scrollWorked;
    }

    public void logout() {
        scrollDownProducts(2);  
        wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

    public boolean isLoginScreenDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}