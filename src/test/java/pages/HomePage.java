package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Locator nút Login trên menu
    private By loginLink = By.xpath("//a[contains(text(), 'Signup / Login')]");
    // Locator nút Products (để test search sau này)
    private By productsLink = By.xpath("//a[contains(text(), 'Products')]");

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public LoginPage clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink));
        driver.findElement(loginLink).click();
        return new LoginPage(driver, wait);
    }
    private By subscribeEmail = By.id("susbscribe_email");
    private By subscribeBtn = By.id("subscribe");
    private By successSubscribeMsg = By.id("success-subscribe");

    public void enterSubscriptionEmail(String email) {
        // Scroll xuống cuối trang
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        wait.until(ExpectedConditions.visibilityOfElementLocated(subscribeEmail));
        driver.findElement(subscribeEmail).sendKeys(email);
        driver.findElement(subscribeBtn).click();
    }

    public boolean isSubscriptionSuccess() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successSubscribeMsg));
            return driver.findElement(successSubscribeMsg).isDisplayed();
        } catch (Exception e) { return false; }
    }
    
    // ... (Các hàm khác tạm thời comment lại hoặc xóa nếu không dùng)
}