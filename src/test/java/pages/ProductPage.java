package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;

    private By addToCartButton = By.linkText("Add to cart");
    private By productName = By.xpath("//h2[@class='name']");
    private By productPrice = By.xpath("//h3[@class='price-container']");
    private By productDesc = By.xpath("//div[@id='more-information']");
    private By productImage = By.xpath("//div[@class='item-active']//img");

    public ProductPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        driver.findElement(addToCartButton).click();
    }
    
    public String getProductName() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productName));
        return driver.findElement(productName).getText();
    }

    public String getProductPrice() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice));
        return driver.findElement(productPrice).getText();
    }
    
    public boolean isDescriptionDisplayed() {
        try {
            return driver.findElement(productDesc).isDisplayed();
        } catch (Exception e) { return false; }
    }
    
    public boolean isImageDisplayed() {
        try {
            return driver.findElement(productImage).isDisplayed();
        } catch (Exception e) { return false; }
    }
}