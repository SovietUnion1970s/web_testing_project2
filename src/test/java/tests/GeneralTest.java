package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.ContactUsPage;
import pages.HomePage;

public class GeneralTest extends BaseTest {

    @Test(description = "TC08: Gửi liên hệ (Contact Us)")
    public void TC08_ContactUs() {
        ContactUsPage contact = new ContactUsPage(driver, wait);
        contact.clickContactUs();
        contact.fillContactForm("Test User", "test@mail.com", "Subject Test", "Message Test");
        // Nếu muốn test upload file: contact.uploadFile("C:\\path\\to\\file.txt");
        contact.clickSubmit();
        
        Assert.assertTrue(contact.isSuccessMessageVisible(), "Gửi liên hệ thất bại!");
        contact.clickHome();
    }

    @Test(description = "TC09: Đăng ký nhận tin (Subscription) tại Homepage")
    public void TC09_Subscription_HomePage() {
        HomePage home = new HomePage(driver, wait);
        home.enterSubscriptionEmail("sub@mail.com");
        Assert.assertTrue(home.isSubscriptionSuccess(), "Subscription thất bại!");
    }
    
    @Test(description = "TC10: Đăng ký nhận tin (Subscription) tại Cart Page")
    public void TC10_Subscription_CartPage() {
        driver.get("https://automationexercise.com/view_cart");
        HomePage home = new HomePage(driver, wait);
        home.enterSubscriptionEmail("sub_cart@mail.com");
        Assert.assertTrue(home.isSubscriptionSuccess());
    }
    
    @Test(description = "TC11: Kiểm tra trang Test Cases")
    public void TC11_VerifyTestCasesPage() {
        driver.findElement(org.openqa.selenium.By.xpath("//a[contains(text(),'Test Cases')]")).click();
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("test_cases"), "Không vào được trang Test Cases!");
    }
    
    @Test(description = "TC12: Kiểm tra Logo trang web")
    public void TC12_VerifyLogo() {
        boolean logo = driver.findElement(org.openqa.selenium.By.cssSelector("img[alt='Website for automation practice']")).isDisplayed();
        Assert.assertTrue(logo, "Logo không hiển thị!");
    }
}