package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// KHÔNG extends BaseTest
public class SignUpPage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;

    // --- 1. Locators ---
    private By usernameInput = By.id("sign-username");
    private By passwordInput = By.id("sign-password");
    private By signUpButton = By.xpath("//div[@id='signInModal']//button[text()='Sign up']");
    private By modalTitle = By.id("signInModalLabel");

    // --- 2. Constructor ---
    public SignUpPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        // Chờ cho cái form (modal) xuất hiện
        wait.until(ExpectedConditions.visibilityOfElementLocated(modalTitle));
    }

    // --- 3. Page Actions ---
    public void enterUsername(String username) {
        driver.findElement(usernameInput).sendKeys(username);
    }
    
    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }
    
    public void clickSignUpButton() {
        driver.findElement(signUpButton).click();
    }
}