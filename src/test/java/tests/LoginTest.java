package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(description = "TC-08: Đăng nhập thành công")
    public void TC08_LoginSuccess() {
        driver.get("https://www.demoblaze.com/");
        
        // Lưu ý: Bạn cần dùng một tài khoản ĐÃ TỒN TẠI. 
        // Nếu test fail, hãy đăng ký tay tài khoản này trên web trước.
        String validUser = "admin"; 
        String validPass = "admin"; 

        HomePage homePage = new HomePage(driver, wait);
        LoginPage loginPage = homePage.openLoginModal();
        
        loginPage.enterUsername(validUser);
        loginPage.enterPassword(validPass);
        loginPage.clickLoginButton();
        
        Assert.assertTrue(loginPage.isWelcomeMessageDisplayed(), 
                          "Đăng nhập thất bại, không thấy Welcome message!");
    }

    @Test(description = "TC-09: Đăng nhập thất bại - Sai mật khẩu")
    public void TC09_LoginFail_WrongPassword() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        LoginPage loginPage = homePage.openLoginModal();
        
        loginPage.enterUsername("admin");
        loginPage.enterPassword("wrongpass123");
        loginPage.clickLoginButton();
        
        String alertText = getAlertText();
        acceptAlert();
        Assert.assertEquals(alertText, "Wrong password.", "Thông báo lỗi không đúng!");
    }
    
    @Test(description = "TC-10: Đăng nhập thất bại - Tài khoản không tồn tại")
    public void TC10_LoginFail_UserNotFound() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        LoginPage loginPage = homePage.openLoginModal();
        
        loginPage.enterUsername("userkhongtontai123456");
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();
        
        String alertText = getAlertText();
        acceptAlert();
        Assert.assertEquals(alertText, "User does not exist.", "Thông báo lỗi không đúng!");
    }
    
    @Test(description = "TC-11: Đăng nhập thất bại - Để trống Username (ECP)")
    public void TC11_LoginFail_EmptyUsername() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        LoginPage loginPage = homePage.openLoginModal();
        
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();
        
        String alertText = getAlertText();
        acceptAlert();
        Assert.assertEquals(alertText, "Please fill out Username and Password.", "Thông báo lỗi không đúng!");
    }
    
    @Test(description = "TC-12: Đăng nhập thất bại - Để trống Password (ECP)")
    public void TC12_LoginFail_EmptyPassword() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        LoginPage loginPage = homePage.openLoginModal();
        
        loginPage.enterUsername("admin");
        loginPage.clickLoginButton();
        
        String alertText = getAlertText();
        acceptAlert();
        Assert.assertEquals(alertText, "Please fill out Username and Password.", "Thông báo lỗi không đúng!");
    }
}