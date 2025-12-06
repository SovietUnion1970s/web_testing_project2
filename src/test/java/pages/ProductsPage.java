package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Locators
    private By productsMenu = By.xpath("//a[@href='/products']");
    private By allProductsTitle = By.xpath("//h2[contains(text(),'All Products')]");
    private By searchInput = By.id("search_product");
    private By searchBtn = By.id("submit_search");
    private By searchedProductsTitle = By.xpath("//h2[contains(text(),'Searched Products')]");
    private By firstProductViewBtn = By.xpath("(//a[contains(text(),'View Product')])[1]");
    
    // Review Locators
    private By nameInput = By.id("name");
    private By emailInput = By.id("email");
    private By reviewInput = By.id("review");
    private By submitReviewBtn = By.id("button-review");
    private By successReviewMsg = By.xpath("//span[contains(text(),'Thank you for your review')]");

    public ProductsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickProductsMenu() {
        driver.findElement(productsMenu).click();
    }

    public boolean isAllProductsDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(allProductsTitle));
            return true;
        } catch (Exception e) { return false; }
    }

    public void searchProduct(String name) {
        driver.findElement(searchInput).sendKeys(name);
        driver.findElement(searchBtn).click();
    }

    public boolean isSearchedProductsDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(searchedProductsTitle));
            return true;
        } catch (Exception e) { return false; }
    }

    public void clickFirstProductView() {
        // Scroll xuống một chút để tránh quảng cáo che
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500)");
        driver.findElement(firstProductViewBtn).click();
    }

    public void writeReview(String name, String email, String review) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(reviewInput).sendKeys(review);
        driver.findElement(submitReviewBtn).click();
    }

    public boolean isReviewSuccess() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successReviewMsg));
            return true;
        } catch (Exception e) { return false; }
    }
 // --- Locators cho Category & Brand ---
    private By womenCategory = By.xpath("//a[normalize-space()='Women']");
    private By dressSubCategory = By.xpath("//a[contains(text(),'Dress')]");
    private By menCategory = By.xpath("//a[normalize-space()='Men']");
    private By tshirtsSubCategory = By.xpath("//a[contains(text(),'Tshirts')]");
    
    private By brandsHeader = By.xpath("//h2[text()='Brands']");
    private By poloBrand = By.xpath("//a[@href='/brand_products/Polo']");
    private By hmBrand = By.xpath("//a[@href='/brand_products/H&M']");
    private By brandTitle = By.cssSelector(".features_items h2");

    public void clickWomenCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(womenCategory)).click();
        wait.until(ExpectedConditions.elementToBeClickable(dressSubCategory)).click();
    }

    public void clickMenCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(menCategory)).click();
        wait.until(ExpectedConditions.elementToBeClickable(tshirtsSubCategory)).click();
    }

    public void clickPoloBrand() {
        // Scroll xuống để thấy Brand
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        wait.until(ExpectedConditions.elementToBeClickable(poloBrand)).click();
    }

    public void clickHMBrand() {
        wait.until(ExpectedConditions.elementToBeClickable(hmBrand)).click();
    }

    public String getBrandTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(brandTitle));
        return driver.findElement(brandTitle).getText();
    }
    
    public boolean isCategoryPageDisplayed(String categoryName) {
        try {
            return driver.findElement(By.xpath("//h2[contains(text(),'"+categoryName+"')]")).isDisplayed();
        } catch (Exception e) { return false; }
    }
}