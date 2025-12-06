package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUsPage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    private By contactLink = By.xpath("//a[contains(text(),'Contact us')]");
    private By nameInput = By.name("name");
    private By emailInput = By.name("email");
    private By subjectInput = By.name("subject");
    private By messageInput = By.id("message");
    private By uploadBtn = By.name("upload_file");
    private By submitBtn = By.name("submit");
    private By successMsg = By.xpath("//div[contains(@class,'status') and contains(text(),'Success')]");
    private By homeBtn = By.xpath("//span[contains(text(),' Home')]");

    public ContactUsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickContactUs() {
        driver.findElement(contactLink).click();
    }

    public void fillContactForm(String name, String email, String subject, String message) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(subjectInput).sendKeys(subject);
        driver.findElement(messageInput).sendKeys(message);
    }

    public void uploadFile(String filePath) {
        driver.findElement(uploadBtn).sendKeys(filePath);
    }

    public void clickSubmit() {
        driver.findElement(submitBtn).click();
        try {
            driver.switchTo().alert().accept(); // Chấp nhận popup alert
        } catch (Exception e) {
            // Không có alert thì bỏ qua
        }
    }

    public boolean isSuccessMessageVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successMsg));
            return driver.findElement(successMsg).isDisplayed();
        } catch (Exception e) { return false; }
    }
    
    public void clickHome() {
        driver.findElement(homeBtn).click();
    }
}