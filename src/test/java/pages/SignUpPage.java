package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select; // Import để chọn Dropdown
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignupPage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // --- Locators Form ---
    private By genderMr = By.id("id_gender1");
    private By passwordInput = By.id("password");
    private By daysSelect = By.id("days");
    private By monthsSelect = By.id("months");
    private By yearsSelect = By.id("years");
    
    private By firstNameInput = By.id("first_name");
    private By lastNameInput = By.id("last_name");
    private By addressInput = By.id("address1");
    private By countrySelect = By.id("country");
    private By stateInput = By.id("state");
    private By cityInput = By.id("city");
    private By zipcodeInput = By.id("zipcode");
    private By mobileInput = By.id("mobile_number");
    
    private By createAccountButton = By.xpath("//button[@data-qa='create-account']");
    private By accountCreatedMessage = By.xpath("//b[contains(text(), 'Account Created!')]");
    private By continueButton = By.xpath("//a[@data-qa='continue-button']");
    private By logoutButton = By.xpath("//a[contains(text(), 'Logout')]");

    public SignupPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void fillAccountDetails(String password, String fName, String lName, String address, String state, String city, String zip, String mobile) {
        // Chọn giới tính Mr.
        wait.until(ExpectedConditions.elementToBeClickable(genderMr)).click();
        
        // Điền password
        driver.findElement(passwordInput).sendKeys(password);
        
        // Chọn ngày sinh (Ví dụ cố định)
        new Select(driver.findElement(daysSelect)).selectByValue("10");
        new Select(driver.findElement(monthsSelect)).selectByValue("5"); // Tháng 5
        new Select(driver.findElement(yearsSelect)).selectByValue("2000");
        
        // Điền địa chỉ
        driver.findElement(firstNameInput).sendKeys(fName);
        driver.findElement(lastNameInput).sendKeys(lName);
        driver.findElement(addressInput).sendKeys(address);
        
        new Select(driver.findElement(countrySelect)).selectByVisibleText("Canada"); // Chọn nước
        
        driver.findElement(stateInput).sendKeys(state);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(zipcodeInput).sendKeys(zip);
        driver.findElement(mobileInput).sendKeys(mobile);
    }
    
    public void clickCreateAccount() {
        // Scroll xuống nút Create rồi click
        WebElement btn = driver.findElement(createAccountButton);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        btn.click();
    }
    
    public boolean isAccountCreated() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(accountCreatedMessage));
            return true;
        } catch (Exception e) { return false; }
    }
    
    public void clickContinue() {
        driver.findElement(continueButton).click();
    }
    
    public void clickLogout() {
        driver.findElement(logoutButton).click();
    }
}