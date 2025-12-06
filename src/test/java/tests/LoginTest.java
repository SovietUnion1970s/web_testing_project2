package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(description = "TC01: Đăng nhập thành công trên AutomationExercise")
    public void TC01_LoginSuccess() {
        HomePage homePage = new HomePage(driver, wait);
        
        // 1. Click nút Login trên menu
        LoginPage loginPage = homePage.clickLoginLink();
        
        // 2. Điền thông tin (Thay bằng tài khoản bạn đã tạo ở Bước 1)
        loginPage.login("email_cua_ban@gmail.com", "pass_cua_ban");
        
        // 3. Verify
        Assert.assertTrue(loginPage.isLoggedIn(), "Đăng nhập thất bại!");
    }
}