package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.ProductsPage; // Đảm bảo bạn đã có ProductsPage của AutomationExercise

public class CartManagementTest extends BaseTest {

    @Test(description = "TC-31: Xóa sản phẩm khỏi giỏ hàng")
    public void TC31_DeleteFromCart() {
        driver.get("https://automationexercise.com/");
        
        // 1. Thêm sản phẩm (Dùng ProductsPage)
        ProductsPage prodPage = new ProductsPage(driver, wait);
        prodPage.clickProductsMenu();
        prodPage.searchProduct("Tshirt"); // Tìm tạm 1 cái để thêm
        prodPage.clickFirstProductView(); // Xem chi tiết
        // Lưu ý: ProductsPage của bạn cần hàm addToCart() click nút thêm vào giỏ
        // Nếu chưa có, hãy thêm vào ProductsPage
        driver.findElement(org.openqa.selenium.By.cssSelector("button.cart")).click(); 
        
        // Chờ modal hiện lên và click "Continue Shopping" hoặc "View Cart"
        // Ở đây ta vào thẳng Cart cho nhanh
        
        // 2. Vào giỏ và Xóa
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.goToCart();
        
        Assert.assertTrue(cartPage.isProductInCart(), "Lỗi: Chưa thêm được sản phẩm!");
        
        cartPage.clickDeleteProduct();
        
        // 3. Verify đã xóa
        Assert.assertTrue(cartPage.isCartEmpty(), "Lỗi: Sản phẩm vẫn còn sau khi xóa!");
    }
    
    @Test(description = "TC-35: Kiểm tra nút Proceed To Checkout")
    public void TC35_CheckCheckoutButton() {
        driver.get("https://automationexercise.com/");
        
        // Cần thêm sản phẩm trước mới hiện nút Checkout
        ProductsPage prodPage = new ProductsPage(driver, wait);
        prodPage.clickProductsMenu();
        prodPage.clickFirstProductView();
        driver.findElement(org.openqa.selenium.By.cssSelector("button.cart")).click();
        
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.goToCart();
        
        // Click nút Checkout (Thay thế cho Place Order)
        cartPage.clickProceedToCheckout();
        
        // Nếu chưa login, nó sẽ hiện modal "Register / Login"
        boolean isModalShown = driver.findElement(org.openqa.selenium.By.xpath("//u[contains(text(),'Register / Login')]")).isDisplayed();
        Assert.assertTrue(isModalShown, "Không hiện yêu cầu Login khi checkout!");
    }
}