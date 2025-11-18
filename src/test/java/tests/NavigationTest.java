package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class NavigationTest extends BaseTest {

    @Test(description = "TC-21: Kiểm tra lọc danh mục Phones")
    public void TC21_FilterPhones() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        homePage.clickCategoryPhones();
        
        // Kiểm tra xem có hiện sản phẩm điện thoại không (Ví dụ: Samsung s6)
        // Chúng ta tái sử dụng hàm clickOnProduct nhưng chỉ để check xem nó có tồn tại không
        // (Nếu không tìm thấy, Selenium sẽ báo lỗi -> Test Fail)
        homePage.clickOnProduct("Samsung galaxy s6");
    }

    @Test(description = "TC-22: Kiểm tra lọc danh mục Laptops")
    public void TC22_FilterLaptops() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        homePage.clickCategoryLaptops();
        // Kiểm tra Laptop Sony vaio i5 có xuất hiện không
        homePage.clickOnProduct("Sony vaio i5");
    }

    @Test(description = "TC-23: Kiểm tra lọc danh mục Monitors")
    public void TC23_FilterMonitors() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        homePage.clickCategoryMonitors();
        // Kiểm tra Màn hình Apple monitor có xuất hiện không
        homePage.clickOnProduct("Apple monitor 24");
    }
    
    @Test(description = "TC-24: Kiểm tra mở/đóng About Us")
    public void TC24_AboutUsFunctionality() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        homePage.openAboutUsModal();
        // Nếu code chạy qua dòng này mà không lỗi nghĩa là Modal đã hiện
        homePage.closeAboutUsModal();
    }
    
    @Test(description = "TC-25: Kiểm tra chức năng Đăng xuất (Logout)")
    public void TC25_LogoutFunctionality() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        // 1. Đăng nhập trước
        LoginPage loginPage = homePage.openLoginModal();
        loginPage.enterUsername("admin");
        loginPage.enterPassword("admin");
        loginPage.clickLoginButton();
        
        // Chờ đăng nhập xong (hiện Welcome admin)
        Assert.assertTrue(loginPage.isWelcomeMessageDisplayed());
        
        // 2. Nhấn Logout
        homePage.clickLogout();
        
        // 3. Kiểm tra nút Log in hiện lại
        Assert.assertTrue(homePage.isLoginLinkDisplayed(), "Lỗi: Đăng xuất không thành công!");
    }
}