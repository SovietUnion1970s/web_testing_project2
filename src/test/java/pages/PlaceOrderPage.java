package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PlaceOrderPage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;

    private By nameInput = By.id("name");
    private By countryInput = By.id("country");
    private By cityInput = By.id("city");
    private By cardInput = By.id("card");
    private By monthInput = By.id("month");
    private By yearInput = By.id("year");
    
    private By purchaseButton = By.xpath("//button[text()='Purchase']");
    private By thankYouMessage = By.xpath("//h2[text()='Thank you for your purchase!']");
    private By okButton = By.xpath("//button[text()='OK']");
    
    private By modalTitle = By.id("orderModalLabel");

    public PlaceOrderPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        wait.until(ExpectedConditions.visibilityOfElementLocated(modalTitle));
    }

    public void fillForm(String name, String country, String city, String card, String month, String year) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(countryInput).sendKeys(country);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(cardInput).sendKeys(card);
        driver.findElement(monthInput).sendKeys(month);
        driver.findElement(yearInput).sendKeys(year);
    }
    
    public void clickPurchase() {
        driver.findElement(purchaseButton).click();
    }
    
    public boolean isThankYouMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(thankYouMessage));
            return driver.findElement(thankYouMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void clickOK() {
        wait.until(ExpectedConditions.elementToBeClickable(okButton));
        driver.findElement(okButton).click();
    }
}