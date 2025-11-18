package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.PlaceOrderPage;
import pages.ProductPage;

public class CheckoutTest extends BaseTest {

    @Test(description = "TC-17: Thanh toán thành công (Happy Path)")
    public void TC17_CheckoutSuccess() {
        driver.get("https://www.demoblaze.com/");
        
        // 1. Thêm sản phẩm vào giỏ
        HomePage homePage = new HomePage(driver, wait);
        ProductPage productPage = homePage.clickOnProduct("Samsung galaxy s6");
        productPage.addToCart();
        acceptAlert();
        
        // 2. Vào giỏ hàng
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.goToCart();
        
        // 3. Nhấn Place Order
        PlaceOrderPage placeOrderPage = cartPage.clickPlaceOrderButton();
        
        // 4. Điền form
        placeOrderPage.fillForm("John Doe", "USA", "New York", "123456789", "12", "2025");
        placeOrderPage.clickPurchase();
        
        // 5. Verify
        Assert.assertTrue(placeOrderPage.isThankYouMessageDisplayed(), "Lỗi: Không thấy tin nhắn cảm ơn!");
        placeOrderPage.clickOK();
    }

    @Test(description = "TC-18: Thanh toán thất bại - Bỏ trống Tên (Check Alert)")
    public void TC18_CheckoutFail_EmptyName() {
        driver.get("https://www.demoblaze.com/");
        
        HomePage homePage = new HomePage(driver, wait);
        ProductPage productPage = homePage.clickOnProduct("Nokia lumia 1520");
        productPage.addToCart();
        acceptAlert();
        
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.goToCart();
        
        PlaceOrderPage placeOrderPage = cartPage.clickPlaceOrderButton();
        
        // Điền thiếu Tên
        placeOrderPage.fillForm("", "USA", "City", "12345", "12", "2025");
        placeOrderPage.clickPurchase();
        
        String alertText = getAlertText();
        acceptAlert();
        Assert.assertEquals(alertText, "Please fill out Name and Creditcard.", "Thông báo lỗi không đúng!");
    }
    
    @Test(description = "TC-19: Thanh toán thất bại - Bỏ trống Thẻ tín dụng (Check Alert)")
    public void TC19_CheckoutFail_EmptyCard() {
        driver.get("https://www.demoblaze.com/");
        
        HomePage homePage = new HomePage(driver, wait);
        ProductPage productPage = homePage.clickOnProduct("Nexus 6");
        productPage.addToCart();
        acceptAlert();
        
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.goToCart();
        
        PlaceOrderPage placeOrderPage = cartPage.clickPlaceOrderButton();
        
        // Điền thiếu Thẻ
        placeOrderPage.fillForm("Jane Doe", "UK", "London", "", "10", "2026");
        placeOrderPage.clickPurchase();
        
        String alertText = getAlertText();
        acceptAlert();
        Assert.assertEquals(alertText, "Please fill out Name and Creditcard.", "Thông báo lỗi không đúng!");
    }
    
    @Test(description = "TC-20: Mua 2 sản phẩm cùng lúc")
    public void TC20_Checkout_MultipleProducts() {
        driver.get("https://www.demoblaze.com/");
        
        HomePage homePage = new HomePage(driver, wait);
        
        // Mua sp 1
        ProductPage p1 = homePage.clickOnProduct("Samsung galaxy s6");
        p1.addToCart();
        acceptAlert();
        driver.navigate().back();
        driver.navigate().back(); 
        
        // Mua sp 2
        ProductPage p2 = homePage.clickOnProduct("Iphone 6 32gb");
        p2.addToCart();
        acceptAlert();
        
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.goToCart();
        PlaceOrderPage placeOrderPage = cartPage.clickPlaceOrderButton();
        
        placeOrderPage.fillForm("VIP User", "Vietnam", "Hanoi", "999999", "01", "2030");
        placeOrderPage.clickPurchase();
        
        Assert.assertTrue(placeOrderPage.isThankYouMessageDisplayed());
        placeOrderPage.clickOK();
    }
}