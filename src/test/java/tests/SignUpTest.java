package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.SignUpPage;

public class SignUpTest extends BaseTest { 

    @Test(description = "TC-03: Kiểm tra Đăng ký thành công")
    public void TC03_SuccessfulSignUp() {
        
        String username = "testuser" + System.currentTimeMillis();
        String password = "password123";
        
        driver.get("https://www.demoblaze.com/");
        
        HomePage homePage = new HomePage(driver, wait); 
        SignUpPage signUpPage = homePage.openSignUpModal();        
        signUpPage.enterUsername(username);
        signUpPage.enterPassword(password);
        signUpPage.clickSignUpButton();
        
        String alertText = getAlertText();
        acceptAlert();
        
        Assert.assertEquals(alertText, "Sign up successful.", 
                            "Thông báo đăng ký không chính xác!");
    }
    
    @Test(description = "TC-04: Kiểm tra Đăng ký thất bại (Bỏ trống Mật khẩu)")
    public void TC04_SignUpWithEmptyPassword() {
        
        String username = "testuser"; 
        
        driver.get("https://www.demoblaze.com/");
        
        HomePage homePage = new HomePage(driver, wait); 
        SignUpPage signUpPage = homePage.openSignUpModal();
        
        signUpPage.enterUsername(username);
        signUpPage.clickSignUpButton();
        
        String alertText = getAlertText();
        acceptAlert();
        
        Assert.assertEquals(alertText, "Please fill out Username and Password.", 
                            "Thông báo lỗi khi bỏ trống password không chính xác!");
    }

    @Test(description = "TC-05: Kiểm tra Đăng ký thất bại (Bỏ trống Tên đăng nhập)")
    public void TC05_SignUpWithEmptyUsername() {
        
        String password = "password123";
        
        driver.get("https://www.demoblaze.com/");
        
        HomePage homePage = new HomePage(driver, wait); 
        SignUpPage signUpPage = homePage.openSignUpModal();
        
        signUpPage.enterPassword(password);
        signUpPage.clickSignUpButton();
        
        String alertText = getAlertText();
        acceptAlert();
        
        Assert.assertEquals(alertText, "Please fill out Username and Password.", 
                            "Thông báo lỗi khi bỏ trống username không chính xác!");
    }
    
    @Test(description = "TC-06: Kiểm tra Đăng ký BVA - Username cực dài (50 ký tự)")
    public void TC06_SignUp_BVA_MaxLenUsername() {
        
        String longUsername = "UserLongNameTestingBoundaryValueAnalysisExample" + System.currentTimeMillis();
        String password = "password123";
        
        driver.get("https://www.demoblaze.com/");
        
        HomePage homePage = new HomePage(driver, wait); 
        SignUpPage signUpPage = homePage.openSignUpModal();
        
        signUpPage.enterUsername(longUsername);
        signUpPage.enterPassword(password);
        signUpPage.clickSignUpButton();
        
        String alertText = getAlertText();
        acceptAlert();
        
        Assert.assertEquals(alertText, "Sign up successful.", 
                            "Lỗi: Hệ thống không chấp nhận username quá dài!");
    }

    @Test(description = "TC-07: Kiểm tra Đăng ký BVA - Username chứa ký tự đặc biệt")
    public void TC07_SignUp_BVA_SpecialChars() {
        
        String specialUsername = "@#$%" + System.currentTimeMillis();
        String password = "password123";
        
        driver.get("https://www.demoblaze.com/");
        
        HomePage homePage = new HomePage(driver, wait); 
        SignUpPage signUpPage = homePage.openSignUpModal();
        
        signUpPage.enterUsername(specialUsername);
        signUpPage.enterPassword(password);
        signUpPage.clickSignUpButton();
        
        String alertText = getAlertText();
        acceptAlert();
        
        Assert.assertEquals(alertText, "Sign up successful.", 
                            "Lỗi: Hệ thống từ chối ký tự đặc biệt!");
    }
}