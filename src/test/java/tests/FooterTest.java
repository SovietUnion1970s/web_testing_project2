package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.CartPage;
import pages.HomePage;

public class FooterTest extends BaseTest {

    @Test(description = "TC-41: Kiểm tra Logo trang web có hiển thị")
    public void TC41_VerifyBrandLogo() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo bị ẩn!");
    }

    @Test(description = "TC-42: Kiểm tra Footer có hiển thị")
    public void TC42_VerifyFooterDisplay() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        Assert.assertTrue(homePage.isFooterDisplayed(), "Footer bị ẩn!");
    }
    
    @Test(description = "TC-43: Kiểm tra thông tin địa chỉ trong Footer")
    public void TC43_VerifyFooterAddress() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        String footerText = homePage.getFooterText();
        Assert.assertTrue(footerText.contains("Address: 2390 El Camino Real"), "Địa chỉ sai!");
    }
    
    @Test(description = "TC-44: Kiểm tra thông tin Email trong Footer")
    public void TC44_VerifyFooterEmail() {
        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver, wait);
        String footerText = homePage.getFooterText();
        Assert.assertTrue(footerText.contains("Email: demo@blazemeter.com"), "Email sai!");
    }
    
    @Test(description = "TC-45: Kiểm tra Footer vẫn hiển thị ở trang Giỏ hàng")
    public void TC45_VerifyFooterInCartPage() {
        driver.get("https://www.demoblaze.com/");
        
        // Vào trang Cart
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.goToCart();
        
        // Kiểm tra Footer vẫn còn đó
        HomePage homePage = new HomePage(driver, wait);
        Assert.assertTrue(homePage.isFooterDisplayed(), "Footer mất khi vào trang Cart!");
    }
}