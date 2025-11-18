package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.ProductPage;

public class ProductDetailTest extends BaseTest {

    @Test(description = "TC-26: Kiểm tra Tên sản phẩm hiển thị đúng")
    public void TC26_VerifyProductName() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        String targetProduct = "Samsung galaxy s6";
        ProductPage productPage = homePage.clickOnProduct(targetProduct);
        
        String actualName = productPage.getProductName();
        Assert.assertEquals(actualName, targetProduct, "Tên sản phẩm hiển thị sai!");
    }

    @Test(description = "TC-27: Kiểm tra Giá sản phẩm hiển thị đúng")
    public void TC27_VerifyProductPrice() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        ProductPage productPage = homePage.clickOnProduct("Samsung galaxy s6");
        
        String priceText = productPage.getProductPrice();
        // Giá mong đợi là $360 (theo web demo)
        Assert.assertTrue(priceText.contains("$360"), "Giá sản phẩm sai hoặc không hiển thị!");
    }

    @Test(description = "TC-28: Kiểm tra Mô tả sản phẩm có hiển thị")
    public void TC28_VerifyProductDescription() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        ProductPage productPage = homePage.clickOnProduct("Nokia lumia 1520");
        
        Assert.assertTrue(productPage.isDescriptionDisplayed(), "Mô tả sản phẩm bị ẩn!");
    }
    
    @Test(description = "TC-29: Kiểm tra Hình ảnh sản phẩm có hiển thị")
    public void TC29_VerifyProductImage() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        ProductPage productPage = homePage.clickOnProduct("Nexus 6");
        
        Assert.assertTrue(productPage.isImageDisplayed(), "Ảnh sản phẩm bị lỗi!");
    }
    
    @Test(description = "TC-30: Kiểm tra sự tồn tại của nút Add to cart")
    public void TC30_VerifyAddToCartButton() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        ProductPage productPage = homePage.clickOnProduct("Iphone 6 32gb");
        
        // Chúng ta thử click, nếu không lỗi nghĩa là nút đó tồn tại và click được
        productPage.addToCart();
        acceptAlert();
    }
}