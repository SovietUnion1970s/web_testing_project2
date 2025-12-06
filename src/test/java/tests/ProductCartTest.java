package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.CartPage;
import pages.ProductsPage;

public class ProductCartTest extends BaseTest {

    @Test(description = "TC16: Verify All Products page")
    public void TC16_VerifyProductsPage() {
        ProductsPage prod = new ProductsPage(driver, wait);
        prod.clickProductsMenu();
        Assert.assertTrue(prod.isAllProductsDisplayed(), "Trang Products không hiển thị!");
    }

    @Test(description = "TC17: Search Product (Happy Path)")
    public void TC17_SearchProduct() {
        ProductsPage prod = new ProductsPage(driver, wait);
        prod.clickProductsMenu();
        prod.searchProduct("Tshirt");
        Assert.assertTrue(prod.isSearchedProductsDisplayed(), "Kết quả tìm kiếm không hiện!");
    }
    
    @Test(description = "TC18: View Product Details")
    public void TC18_ViewProductDetails() {
        ProductsPage prod = new ProductsPage(driver, wait);
        prod.clickProductsMenu();
        prod.clickFirstProductView();
        Assert.assertTrue(driver.getCurrentUrl().contains("product_details"));
    }

    @Test(description = "TC19: Add Product to Cart from Homepage")
    public void TC19_AddToCart_Home() {
        CartPage cart = new CartPage(driver, wait);
        cart.addFirstProductToCart(); // Hàm này đã có trong CartPage mới
        cart.clickViewCartFromModal();
        Assert.assertTrue(cart.isProductInCart(), "Giỏ hàng rỗng!");
    }

    @Test(description = "TC20: Remove Product from Cart")
    public void TC20_RemoveFromCart() {
        CartPage cart = new CartPage(driver, wait);
        cart.addFirstProductToCart();
        cart.clickViewCartFromModal();
        cart.clickDeleteProduct();
        Assert.assertTrue(cart.isCartEmpty(), "Xóa thất bại!");
    }

    @Test(description = "TC21: Write Review Success")
    public void TC21_WriteReview() {
        ProductsPage prod = new ProductsPage(driver, wait);
        prod.clickProductsMenu();
        prod.clickFirstProductView();
        prod.writeReview("Tester", "test@mail.com", "Good product!");
        Assert.assertTrue(prod.isReviewSuccess(), "Review thất bại!");
    }
    
    @Test(description = "TC22: Search Product (Empty Keyword)")
    public void TC22_SearchEmpty() {
        ProductsPage prod = new ProductsPage(driver, wait);
        prod.clickProductsMenu();
        prod.searchProduct(""); 
        Assert.assertTrue(prod.isAllProductsDisplayed());
    }
    
    @Test(description = "TC23: Verify Cart Menu Clickable")
    public void TC23_CartMenu() {
        CartPage cart = new CartPage(driver, wait);
        cart.goToCart(); // Hàm này là clickCartMenu trong CartPage cũ, nếu bạn dùng code mới thì là goToCart()
        // Để đồng bộ với code CartPage mới nhất mình gửi, hãy dùng goToCart() hoặc đảm bảo goToCart gọi đúng locator
        Assert.assertTrue(driver.getCurrentUrl().contains("view_cart"));
    }
    
    @Test(description = "TC24: Verify Category Title")
    public void TC24_CategoryTitle() {
        boolean isDisplayed = driver.findElement(org.openqa.selenium.By.xpath("//h2[text()='Category']")).isDisplayed();
        Assert.assertTrue(isDisplayed);
    }
    
    @Test(description = "TC25: Verify Brands Title")
    public void TC25_BrandsTitle() {
        boolean isDisplayed = driver.findElement(org.openqa.selenium.By.xpath("//h2[text()='Brands']")).isDisplayed();
        Assert.assertTrue(isDisplayed);
    }
    
    @Test(description = "TC26: Verify Scroll Up Button")
    public void TC26_ScrollUp() {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        boolean isDisplayed = driver.findElement(org.openqa.selenium.By.id("scrollUp")).isDisplayed();
        Assert.assertTrue(isDisplayed);
    }
    
    @Test(description = "TC27: Verify Footer Widget")
    public void TC27_FooterWidget() {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        boolean isDisplayed = driver.findElement(org.openqa.selenium.By.className("footer-widget")).isDisplayed();
        Assert.assertTrue(isDisplayed);
    }
    
    @Test(description = "TC28: Review Fail (Missing Name)")
    public void TC28_ReviewFail_NoName() {
        ProductsPage prod = new ProductsPage(driver, wait);
        prod.clickProductsMenu();
        prod.clickFirstProductView();
        prod.writeReview("", "test@mail.com", "Good!"); 
        Assert.assertFalse(prod.isReviewSuccess());
    }
    
    @Test(description = "TC29: Review Fail (Missing Email)")
    public void TC29_ReviewFail_NoEmail() {
        ProductsPage prod = new ProductsPage(driver, wait);
        prod.clickProductsMenu();
        prod.clickFirstProductView();
        
        // ĐÃ SỬA LỖI CÚ PHÁP Ở ĐÂY (Bỏ dấu ngoặc thừa)
        prod.writeReview("Name", "", "Good!");
        
        Assert.assertFalse(prod.isReviewSuccess());
    }
    
    @Test(description = "TC30: Add to cart and Continue Shopping")
    public void TC30_AddContinue() {
        CartPage cart = new CartPage(driver, wait);
        
        // Hai hàm này bây giờ đã CÓ trong CartPage mới nhất
        cart.addFirstProductToCart();
        cart.clickContinueShopping();
        
        // Vẫn ở trang cũ
        Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"));
    }
}