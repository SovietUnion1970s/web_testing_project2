package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.CartPage; // import
import pages.HomePage;
import pages.ProductPage;

public class CartTest extends BaseTest { // <-- VẪN KẾ THỪA BaseTest

    @Test(description = "TC-01: Kiểm tra Thêm vào giỏ hàng thành công")
    public void TC01_AddProductToCart() {
        driver.get("https://www.demoblaze.com/");
        
        // Sửa: Truyền 'driver' và 'wait' vào
        HomePage homePage = new HomePage(driver, wait); 
        
        ProductPage productPage = homePage.clickOnProduct("Samsung galaxy s6");
        productPage.addToCart();
        
        // Gọi hàm tiện ích từ BaseTest
        acceptAlert(); 
    }

    @Test(description = "TC-02: Kiểm tra sản phẩm có trong giỏ hàng")
    public void TC02_VerifyProductIsInCart() {
        driver.get("https://www.demoblaze.com/");
        
        // Sửa: Truyền 'driver' và 'wait' vào
        HomePage homePage = new HomePage(driver, wait); 
        ProductPage productPage = homePage.clickOnProduct("Samsung galaxy s6");
        productPage.addToCart();
        acceptAlert();
        
        // Sửa: Truyền 'driver' và 'wait' vào
        CartPage cartPage = new CartPage(driver, wait); 
        cartPage.goToCart();
        
        Assert.assertTrue(cartPage.isProductInCart(), 
                           "Lỗi: Sản phẩm 'Samsung galaxy s6' không có trong giỏ hàng!");
    }
}