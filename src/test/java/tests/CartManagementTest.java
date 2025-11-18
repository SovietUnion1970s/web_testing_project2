package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

public class CartManagementTest extends BaseTest {

    @Test(description = "TC-31: Xóa sản phẩm khỏi giỏ hàng")
    public void TC31_DeleteFromCart() {
        driver.get("https://www.demoblaze.com/");
        
        // 1. Thêm 1 sản phẩm
        HomePage homePage = new HomePage(driver, wait);
        ProductPage productPage = homePage.clickOnProduct("Nexus 6");
        productPage.addToCart();
        acceptAlert();
        
        // 2. Vào giỏ và Xóa
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.goToCart();
        cartPage.clickDeleteProduct();
        
        // 3. Kiểm tra sản phẩm biến mất (Verify)
        Assert.assertFalse(cartPage.isProductInCart(), "Lỗi: Sản phẩm vẫn còn sau khi xóa!");
    }
    
    @Test(description = "TC-32: Kiểm tra Tổng tiền (Total Price) hiển thị")
    public void TC32_CheckTotalPrice() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        ProductPage productPage = homePage.clickOnProduct("Samsung galaxy s6");
        productPage.addToCart();
        acceptAlert();
        
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.goToCart();
        
        String price = cartPage.getTotalPrice();
        Assert.assertFalse(price.isEmpty(), "Lỗi: Tổng tiền bị rỗng!");
    }

    @Test(description = "TC-33: Thêm nhiều sản phẩm vào giỏ")
    public void TC33_AddMultipleItems() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        // Sp 1
        homePage.clickOnProduct("Iphone 6 32gb").addToCart();
        acceptAlert();
        driver.navigate().back(); driver.navigate().back();
        
        // Sp 2
        homePage.clickOnProduct("Sony vaio i5").addToCart();
        acceptAlert();
        
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.goToCart();
        
        Assert.assertTrue(cartPage.isProductInCart()); // Check có sản phẩm
    }
    
    @Test(description = "TC-34: Kiểm tra giỏ hàng trống khi chưa mua gì")
    public void TC34_CheckEmptyCart() {
        driver.get("https://www.demoblaze.com/cart.html");
        CartPage cartPage = new CartPage(driver, wait);
        
        // Không có sản phẩm nào -> Hàm trả về false
        Assert.assertFalse(cartPage.isProductInCart());
    }
    
    @Test(description = "TC-35: Kiểm tra nút Place Order hiển thị")
    public void TC35_CheckPlaceOrderButton() {
        driver.get("https://www.demoblaze.com/cart.html");
        CartPage cartPage = new CartPage(driver, wait);
        // Click thử, nếu mở được form thì OK (Dùng hàm cũ đã viết)
        cartPage.clickPlaceOrderButton();
    }
}