package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;

public class RegisterTest extends BaseTest {

    @Test(description = "TC02: Đăng ký tài khoản mới và Đăng nhập lại")
    public void TC02_RegisterAndLogin() {
        HomePage homePage = new HomePage(driver, wait);
        
        // Tạo dữ liệu test ngẫu nhiên để không bị trùng
        String timestamp = String.valueOf(System.currentTimeMillis());
        String name = "User" + timestamp;
        String email = "test" + timestamp + "@gmail.com";
        String password = "Password123";
        
        // --- BƯỚC 1: ĐĂNG KÝ ---
        System.out.println("1. Bắt đầu đăng ký với Email: " + email);
        
        LoginPage loginPage = homePage.clickLoginLink();
        loginPage.signup(name, email);
        
        SignupPage signupPage = new SignupPage(driver, wait);
        signupPage.fillAccountDetails(password, "Loc", "Nguyen", "123 Street", "Hanoi", "Hanoi", "10000", "0987654321");
        signupPage.clickCreateAccount();
        
        // Verify tạo thành công
        Assert.assertTrue(signupPage.isAccountCreated(), "Lỗi: Không thấy thông báo Account Created!");
        
        signupPage.clickContinue();
        
        // --- BƯỚC 2: LOGOUT ---
        System.out.println("2. Đăng ký thành công. Đang Logout...");
        signupPage.clickLogout();
        
        // --- BƯỚC 3: ĐĂNG NHẬP LẠI ---
        System.out.println("3. Đăng nhập lại với tài khoản vừa tạo...");
        // Lúc này đang ở trang Login rồi, không cần click link nữa
        
        loginPage.login(email, password);
        
        // Verify đăng nhập thành công
        Assert.assertTrue(loginPage.isLoggedIn(), "Lỗi: Đăng nhập lại thất bại!");
        System.out.println("=> TEST PASS: Đăng ký và Đăng nhập thành công!");
    }
}