package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.mobile.test.LoginTest;

import base.BaseTest;
import pages.LoginPage;
import pages.HomePage;
import pages.ProductsPage;
import pages.CartPage;

public class SwagLabs extends BaseTest {

    @Test
    public void loginSelectAddRemoveAndGoBackToProducts() {

        // Initialize Login Page
        LoginPage loginPage = new LoginPage(driver);

        // ✅ Correct: use loginPage instance, not LoginTest class
        System.out.println("Username field displayed: " + LoginTest.isUsernameFieldDisplayed());
        System.out.println("Password field displayed: " + LoginTest.isPasswordFieldDisplayed());
        System.out.println("Login Button displayed: " + LoginTest.isLoginButtonDisplayed());

        // ---------- Invalid Login ----------
        loginPage.login("invalid_user", "wrong_password");
        Assert.assertTrue(
                loginPage.isErrorMessageDisplayed(),
                "Error message not displayed for invalid login"
        );
        System.out.println("Username and password do not match");

        // ---------- Valid Login ----------
        loginPage.login("standard_user", "secret_sauce");

        // Initialize Home Page
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(
                homePage.isHomeScreenDisplayed(),
                "Home screen not displayed after login"
        );

        homePage.clickOnProduct();

        // Initialize Products Page
        ProductsPage productPage = new ProductsPage(driver);
        Assert.assertTrue(
                productPage.isProductDetailScreenDisplayed(),
                "Product detail screen not displayed"
        );

        // Get product details
        String productName = productPage.getProductName();
        String productPrice = productPage.getProductPrice();

        Assert.assertFalse(productName.isEmpty(), "Product name is empty");
        Assert.assertFalse(productPrice.isEmpty(), "Product price is empty");
        System.out.println("Product home screen is displayed");

        System.out.println("Selected Product: " + productName + " | Price: " + productPrice);

        // Add to cart
        productPage.addProductToCart();
        Assert.assertTrue(
                productPage.isProductAddedToCart(),
                "Product not added to cart"
        );
        System.out.println("Cart badge count updated.");

        // Go to cart
        productPage.clickCartIcon();
        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(
                cartPage.isCartScreenDisplayed(),
                "Cart screen not displayed"
        );

        // Remove from cart
        cartPage.removeFirstItem();
        System.out.println("Product removed from cart: " + productName);

        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Cart is not empty after removing product"
        );

        cartPage.clickContinueShopping();

        // Logout
        productPage.logout();

        Assert.assertTrue(
                productPage.isLoginScreenDisplayed(),
                "Login screen not displayed after logout"
        );

        System.out.println("Logout successful and login screen displayed");
    }
}