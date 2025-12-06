package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions; // Cần import cái này để Hover chuột
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;

    // --- Locators Cũ (Quản lý giỏ hàng) ---
    private By cartMenuLink = By.xpath("//a[contains(text(),'Cart')]");
    private By deleteBtn = By.className("cart_quantity_delete"); 
    private By proceedCheckoutBtn = By.xpath("//a[text()='Proceed To Checkout']"); 
    private By emptyCartMsg = By.id("empty_cart");
    private By productRow = By.xpath("//tbody//tr");

    // --- Locators Mới (Thêm sản phẩm) ---
    // Khung sản phẩm đầu tiên (để hover chuột vào)
    private By firstProductContainer = By.xpath("(//div[@class='product-image-wrapper'])[1]");
    // Nút "Add to cart" hiện ra sau khi hover
    private By addToCartOverlayBtn = By.xpath("(//div[@class='product-overlay']//a[@data-product-id='1'])[1]");
    // Nút "Continue Shopping" trong popup
    private By continueShoppingBtn = By.xpath("//button[text()='Continue Shopping']");
    // Link "View Cart" trong popup
    private By viewCartLink = By.xpath("//u[text()='View Cart']");

    // --- Constructor ---
    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // --- Actions ---
    
    // 1. Vào trang giỏ hàng
    public void goToCart() {
        try {
            driver.findElement(cartMenuLink).click();
        } catch (Exception e) {
            driver.get("https://automationexercise.com/view_cart");
        }
    }
    
    // 2. Xóa sản phẩm
    public void clickDeleteProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteBtn));
        driver.findElement(deleteBtn).click();
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }
    
    // 3. Click nút Checkout
    public void clickProceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedCheckoutBtn));
        driver.findElement(proceedCheckoutBtn).click();
    }
    
    // 4. Kiểm tra có sản phẩm
    public boolean isProductInCart() {
        return driver.findElements(productRow).size() > 0;
    }
    
    // 5. Kiểm tra giỏ rỗng
    public boolean isCartEmpty() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMsg));
            return true;
        } catch (Exception e) { return false; }
    }

    // --- CÁC HÀM BẠN ĐANG THIẾU (SỬA LỖI TẠI ĐÂY) ---

    // 6. Thêm sản phẩm đầu tiên vào giỏ (Có Hover chuột)
    public void addFirstProductToCart() {
        // Scroll xuống một chút để thấy sản phẩm
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500)");

        // Hover chuột vào ảnh sản phẩm để hiện nút Add to cart
        Actions action = new Actions(driver);
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(firstProductContainer));
        action.moveToElement(product).perform();
        
        // Click nút Add to cart
        wait.until(ExpectedConditions.elementToBeClickable(addToCartOverlayBtn));
        driver.findElement(addToCartOverlayBtn).click();
    }

    // 7. Click nút "Continue Shopping"
    public void clickContinueShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingBtn));
        driver.findElement(continueShoppingBtn).click();
    }

    // 8. Click link "View Cart" từ popup
    public void clickViewCartFromModal() {
        wait.until(ExpectedConditions.elementToBeClickable(viewCartLink));
        driver.findElement(viewCartLink).click();
    }
}