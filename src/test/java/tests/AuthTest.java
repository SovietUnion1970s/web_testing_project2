package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class AuthTest extends BaseTest {

    @Test(description = "TC03: Login thất bại - Sai Email")
    public void TC03_LoginFail_IncorrectEmail() {
        HomePage home = new HomePage(driver, wait);
        LoginPage login = home.clickLoginLink();
        login.login("wrong_email@test.com", "123456");
        // Website này không chuyển trang nếu login sai, vẫn ở trang login
        // Bạn có thể check URL hoặc check thông báo lỗi (nếu có locator)
        Assert.assertFalse(login.isLoggedIn(), "Lẽ ra không được login thành công!");
    }

    @Test(description = "TC04: Login thất bại - Sai Password")
    public void TC04_LoginFail_IncorrectPassword() {
        HomePage home = new HomePage(driver, wait);
        LoginPage login = home.clickLoginLink();
        // Dùng email đúng (đã tạo ở RegisterTest) nhưng pass sai
        login.login("test_demo_123@gmail.com", "wrongpass");
        Assert.assertFalse(login.isLoggedIn());
    }

    @Test(description = "TC05: Đăng ký thất bại - Email đã tồn tại")
    public void TC05_RegisterFail_ExistingEmail() {
        HomePage home = new HomePage(driver, wait);
        LoginPage login = home.clickLoginLink();
        
        // Dùng email đã đăng ký ở RegisterTest
        login.signup("User Existing", "test_demo_123@gmail.com");
        
        // Trang web sẽ hiện thông báo "Email Address already exist!"
        // Kiểm tra xem có chuyển sang trang Signup chi tiết không (Nếu không chuyển là Pass)
        boolean isStillOnLoginPage = driver.getCurrentUrl().contains("login");
        Assert.assertTrue(isStillOnLoginPage, "Lẽ ra không được chuyển trang!");
    }
    
    @Test(description = "TC06: Login với Email để trống")
    public void TC06_LoginFail_EmptyEmail() {
        HomePage home = new HomePage(driver, wait);
        LoginPage login = home.clickLoginLink();
        login.login("", "123456");
        // Browser sẽ hiện validation message html5, Selenium khó bắt
        // Ta check đơn giản là chưa login đc
        Assert.assertFalse(login.isLoggedIn());
    }
    
    @Test(description = "TC07: Login với Password để trống")
    public void TC07_LoginFail_EmptyPassword() {
        HomePage home = new HomePage(driver, wait);
        LoginPage login = home.clickLoginLink();
        login.login("test_demo_123@gmail.com", "");
        Assert.assertFalse(login.isLoggedIn());
    }
}