package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactPage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;

    // --- 1. Locators ---
    private By contactEmail = By.id("recipient-email");
    private By contactName = By.id("recipient-name");
    private By contactMessage = By.id("message-text");
    private By sendMessageButton = By.xpath("//button[text()='Send message']");
    private By modalTitle = By.id("exampleModalLabel");

    // --- 2. Constructor ---
    public ContactPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        // Chờ form hiện ra
        wait.until(ExpectedConditions.visibilityOfElementLocated(modalTitle));
    }

    // --- 3. Page Actions ---
    public void enterEmail(String email) {
        driver.findElement(contactEmail).sendKeys(email);
    }
    
    public void enterName(String name) {
        driver.findElement(contactName).sendKeys(name);
    }
    
    public void enterMessage(String message) {
        driver.findElement(contactMessage).sendKeys(message);
    }
    
    public void clickSendMessage() {
        driver.findElement(sendMessageButton).click();
    }
}