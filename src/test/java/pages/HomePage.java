package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // --- Locators Menu ---
    private By loginLink = By.xpath("//a[contains(text(), 'Signup / Login')]");
    private By productsLink = By.xpath("//a[contains(text(), 'Products')]");
    private By cartLink = By.xpath("//a[contains(text(), 'Cart')]");
    private By contactLink = By.xpath("//a[contains(text(),'Contact us')]");

    // --- Locators Subscription (Footer) ---
    private By subscribeEmail = By.id("susbscribe_email");
    private By subscribeBtn = By.id("subscribe");
    private By successSubscribeMsg = By.id("success-subscribe");

    // --- Locators Recommended & Scroll ---
    private By recommendedTitle = By.xpath("//h2[contains(text(),'recommended items')]");
    private By addRecommendedBtn = By.xpath("(//div[@class='item active']//a[contains(@class,'add-to-cart')])[1]");
    private By scrollUpBtn = By.id("scrollUp");
    private By mainHeader = By.xpath("//h2[contains(text(),'Full-Fledged practice website')]");

    // --- Constructor ---
    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // --- Actions: Menu Navigation ---
    public LoginPage clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink));
        driver.findElement(loginLink).click();
        return new LoginPage(driver, wait);
    }
    
    public void clickProductsMenu() {
        driver.findElement(productsLink).click();
    }
    
    public void clickCartMenu() {
        driver.findElement(cartLink).click();
    }
    
    public void clickContactUs() {
        driver.findElement(contactLink).click();
    }

    // --- Actions: Subscription ---
    public void enterSubscriptionEmail(String email) {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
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

    // --- Actions: Recommended Items & Scroll ---
    public boolean isRecommendedItemsVisible() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(recommendedTitle));
            return driver.findElement(recommendedTitle).isDisplayed();
        } catch (Exception e) { return false; }
    }

    public void addRecommendedItemToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addRecommendedBtn)).click();
    }

    public void clickScrollUpArrow() {
        wait.until(ExpectedConditions.elementToBeClickable(scrollUpBtn)).click();
    }

    public boolean isMainHeaderVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
            return driver.findElement(mainHeader).isDisplayed();
        } catch (Exception e) { return false; }
    }
    
    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }
    
    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0)");
    }
}