package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// KHÔNG extends BaseTest
public class HomePage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;

    // --- 1. Locators ---
    private By signUpMenuLink = By.id("signin2");
    private By logInMenuLink = By.id("login2");

    // --- 2. Constructor ---
    // Constructor bây giờ nhận cả 'driver' và 'wait'
    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // --- 3. Page Actions ---
    
    public ProductPage clickOnProduct(String productName) {
        By productLink = By.linkText(productName);
        System.out.println("Đang chờ sản phẩm '" + productName + "' xuất hiện...");
        wait.until(ExpectedConditions.elementToBeClickable(productLink));
        driver.findElement(productLink).click();
        
        // Truyền 'driver' và 'wait' cho trang tiếp theo
        return new ProductPage(driver, wait);
    }
    
    public SignUpPage openSignUpModal() {
        System.out.println("Đang click nút 'Sign up' trên menu...");
        wait.until(ExpectedConditions.elementToBeClickable(signUpMenuLink));
        driver.findElement(signUpMenuLink).click();
        
        // Truyền 'driver' và 'wait' cho trang tiếp theo
        return new SignUpPage(driver, wait); 
    }
    public LoginPage openLoginModal() {
        System.out.println("Đang click nút 'Log in' trên menu...");
        wait.until(ExpectedConditions.elementToBeClickable(logInMenuLink));
        driver.findElement(logInMenuLink).click();
        return new LoginPage(driver, wait); 
    }
 // Locator cho nút Contact
    private By contactMenuLink = By.linkText("Contact");

    /**
     * Hàm mở form Contact
     */
    public ContactPage openContactModal() {
        System.out.println("Đang click nút 'Contact' trên menu...");
        wait.until(ExpectedConditions.elementToBeClickable(contactMenuLink));
        driver.findElement(contactMenuLink).click();
        return new ContactPage(driver, wait); 
    }
 // --- LOCATORS MỚI CHO NAVIGATION ---
    private By phonesCategory = By.linkText("Phones");
    private By laptopsCategory = By.linkText("Laptops");
    private By monitorsCategory = By.linkText("Monitors");
    
    private By logoutLink = By.id("logout2");
    private By loginLink = By.id("login2");
    
    private By aboutUsLink = By.linkText("About us");
    private By aboutUsModalTitle = By.id("videoModalLabel");
    private By closeAboutUsButton = By.xpath("//div[@id='videoModal']//button[text()='Close']");

    // --- ACTIONS MỚI ---
    
    public void clickCategoryPhones() {
        wait.until(ExpectedConditions.elementToBeClickable(phonesCategory));
        driver.findElement(phonesCategory).click();
        // Chờ một chút cho danh sách load lại (Dùng sleep ngắn cho đơn giản với AJAX)
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }

    public void clickCategoryLaptops() {
        wait.until(ExpectedConditions.elementToBeClickable(laptopsCategory));
        driver.findElement(laptopsCategory).click();
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }

    public void clickCategoryMonitors() {
        wait.until(ExpectedConditions.elementToBeClickable(monitorsCategory));
        driver.findElement(monitorsCategory).click();
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }
    
    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        driver.findElement(logoutLink).click();
    }
    
    public boolean isLoginLinkDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginLink));
            return true;
        } catch (Exception e) { return false; }
    }
    
    public void openAboutUsModal() {
        driver.findElement(aboutUsLink).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(aboutUsModalTitle));
    }
    
    public void closeAboutUsModal() {
        wait.until(ExpectedConditions.elementToBeClickable(closeAboutUsButton));
        driver.findElement(closeAboutUsButton).click();
    }
    private By nextButton = By.id("next2");
    private By prevButton = By.id("prev2");
    private By carouselImage = By.cssSelector(".carousel-item.active img");

    public void clickNextPage() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton));
        driver.findElement(nextButton).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
    }

    public void clickPrevPage() {
        wait.until(ExpectedConditions.elementToBeClickable(prevButton));
        driver.findElement(prevButton).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
    }
    
    public boolean isCarouselImageDisplayed() {
        try {
            return driver.findElement(carouselImage).isDisplayed();
        } catch (Exception e) { return false; }
    }
    private By brandLogo = By.id("nava");
    private By footerSection = By.id("footc");
    
    public boolean isLogoDisplayed() {
        try {
            return driver.findElement(brandLogo).isDisplayed();
        } catch (Exception e) { return false; }
    }
    
    public boolean isFooterDisplayed() {
        try {
            return driver.findElement(footerSection).isDisplayed();
        } catch (Exception e) { return false; }
    }
    
    public String getFooterText() {
        return driver.findElement(footerSection).getText();
    }
}