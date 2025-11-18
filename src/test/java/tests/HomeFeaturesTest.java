package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;

public class HomeFeaturesTest extends BaseTest {

    @Test(description = "TC-36: Kiểm tra nút Next (Phân trang)")
    public void TC36_PaginationNext() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        homePage.clickNextPage();
        // Nếu click không lỗi là Pass
    }

    @Test(description = "TC-37: Kiểm tra nút Previous (Phân trang)")
    public void TC37_PaginationPrevious() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        homePage.clickNextPage(); // Qua trang 2
        homePage.clickPrevPage(); // Về trang 1
    }
    
    @Test(description = "TC-38: Kiểm tra Slide ảnh (Carousel) có hiển thị")
    public void TC38_CheckCarouselDisplay() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        Assert.assertTrue(homePage.isCarouselImageDisplayed(), "Slide ảnh không hiển thị!");
    }
    
    @Test(description = "TC-39: Kiểm tra Refresh trang chủ")
    public void TC39_ReloadHomePage() {
        driver.get("https://www.demoblaze.com/");
        driver.navigate().refresh();
        HomePage homePage = new HomePage(driver, wait);
        Assert.assertTrue(homePage.isCarouselImageDisplayed());
    }
    
    @Test(description = "TC-40: Kiểm tra điều hướng về Home từ trang khác")
    public void TC40_NavigateBackHome() {
        driver.get("https://www.demoblaze.com/cart.html"); // Đang ở Cart
        driver.findElement(org.openqa.selenium.By.partialLinkText("Home")).click(); // Click Home
        
        HomePage homePage = new HomePage(driver, wait);
        Assert.assertTrue(homePage.isCarouselImageDisplayed(), "Không về được trang chủ!");
    }
}