package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductPage;

public class EndToEndTest extends BaseTest {

    @Test(description = "TC-46: Luồng E2E - Login -> Xem sản phẩm -> Logout")
    public void TC46_LoginViewLogout() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        
        // 1. Login
        LoginPage loginPage = homePage.openLoginModal();
        loginPage.enterUsername("admin");
        loginPage.enterPassword("admin");
        loginPage.clickLoginButton();
        Assert.assertTrue(loginPage.isWelcomeMessageDisplayed());
        
        // 2. Xem sản phẩm
        homePage.clickOnProduct("Samsung galaxy s6");
        
        // 3. Quay về Home và Logout
        driver.navigate().back();
        homePage.clickLogout();
        Assert.assertTrue(homePage.isLoginLinkDisplayed());
    }

    @Test(description = "TC-47: Kiểm tra Tiêu đề trang web (Page Title)")
    public void TC47_VerifyPageTitle() {
        driver.get("https://www.demoblaze.com/");
        String title = driver.getTitle();
        Assert.assertEquals(title, "STORE", "Tiêu đề trang web sai!");
    }
    
    @Test(description = "TC-48: Kiểm tra URL hiện tại")
    public void TC48_VerifyCurrentURL() {
        driver.get("https://www.demoblaze.com/");
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("demoblaze.com"), "URL không đúng!");
    }
    
    @Test(description = "TC-49: Click Logo để quay về trang chủ")
    public void TC49_ClickLogoToHome() {
        driver.get("https://www.demoblaze.com/cart.html"); // Đang ở Cart
        
        // Click vào Logo (id='nava') đã định nghĩa trong HomePage
        driver.findElement(org.openqa.selenium.By.id("nava")).click();
        
        // Kiểm tra URL quay về Home
        try { Thread.sleep(1000); } catch (Exception e) {} // Chờ url đổi
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.equals("https://www.demoblaze.com/") || url.contains("index.html"));
    }
    
    @Test(description = "TC-50: Kiểm tra sự tồn tại của thanh Menu chính")
    public void TC50_VerifyNavigationBar() {
        driver.get("https://www.demoblaze.com/");
        boolean hasNavbar = driver.findElement(org.openqa.selenium.By.id("navbarExample")).isDisplayed();
        Assert.assertTrue(hasNavbar, "Thanh menu chính bị mất!");
    }
}