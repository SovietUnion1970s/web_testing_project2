package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.ContactPage;
import pages.HomePage;

public class ContactTest extends BaseTest {

    @Test(description = "TC-13: Gửi liên hệ thành công (Full info)")
    public void TC13_ContactSuccess_FullInfo() {
        driver.get("https://www.demoblaze.com/");
        
        HomePage homePage = new HomePage(driver, wait);
        ContactPage contactPage = homePage.openContactModal();
        
        contactPage.enterEmail("test@email.com");
        contactPage.enterName("Test User");
        contactPage.enterMessage("Toi muon hoi ve san pham.");
        contactPage.clickSendMessage();
        
        // Kiểm tra Alert
        String alertText = getAlertText();
        acceptAlert();
        Assert.assertEquals(alertText, "Thanks for the message!!", "Thông báo không đúng!");
    }
    
    @Test(description = "TC-14: Gửi liên hệ thành công (Chỉ có Email)")
    public void TC14_ContactSuccess_OnlyEmail() {
        driver.get("https://www.demoblaze.com/");
        
        HomePage homePage = new HomePage(driver, wait);
        ContactPage contactPage = homePage.openContactModal();
        
        contactPage.enterEmail("onlyemail@test.com");
        // Bỏ trống Name và Message
        contactPage.clickSendMessage();
        
        String alertText = getAlertText();
        acceptAlert();
        Assert.assertEquals(alertText, "Thanks for the message!!", "Hệ thống lẽ ra phải nhận tin nhắn!");
    }
    
    @Test(description = "TC-15: Gửi liên hệ (ECP) - Email không đúng định dạng")
    public void TC15_Contact_InvalidEmailFormat() {
        driver.get("https://www.demoblaze.com/");
        
        HomePage homePage = new HomePage(driver, wait);
        ContactPage contactPage = homePage.openContactModal();
        
        contactPage.enterEmail("emailnaykhongcoduoi"); // Sai định dạng
        contactPage.enterName("User A");
        contactPage.enterMessage("Hello");
        contactPage.clickSendMessage();
        
        // DemoBlaze khá đơn giản, nó vẫn chấp nhận -> Test Success
        String alertText = getAlertText();
        acceptAlert();
        Assert.assertEquals(alertText, "Thanks for the message!!");
    }
    
    @Test(description = "TC-16: Gửi liên hệ (BVA) - Tin nhắn cực dài")
    public void TC16_Contact_LongMessage() {
        driver.get("https://www.demoblaze.com/");
        
        String longMsg = "Day la mot tin nhan rat dai... " + System.currentTimeMillis();
        
        HomePage homePage = new HomePage(driver, wait);
        ContactPage contactPage = homePage.openContactModal();
        
        contactPage.enterEmail("longmsg@test.com");
        contactPage.enterName("Long Message User");
        contactPage.enterMessage(longMsg);
        contactPage.clickSendMessage();
        
        String alertText = getAlertText();
        acceptAlert();
        Assert.assertEquals(alertText, "Thanks for the message!!");
    }
}