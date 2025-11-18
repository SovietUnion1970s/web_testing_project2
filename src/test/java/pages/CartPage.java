package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// KHÔNG extends BaseTest
public class CartPage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;

    // --- 1. Locators ---
    private By cartMenuLink = By.id("cartur");
    private By productInCart = By.xpath("//tbody[@id='tbodyid']//td[text()='Samsung galaxy s6']");

    // --- 2. Constructor ---
    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // --- 3. Page Actions ---
    public void goToCart() {
        System.out.println("Đang click vào menu 'Cart'...");
        wait.until(ExpectedConditions.elementToBeClickable(cartMenuLink));
        driver.findElement(cartMenuLink).click();
    }
    
    public boolean isProductInCart() {
        System.out.println("Đang chờ sản phẩm xuất hiện trong giỏ hàng...");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(productInCart));
            return true;
        } catch (Exception e) {
            System.out.println("Không tìm thấy sản phẩm trong giỏ hàng.");
            return false;
        }
    }
 // Locator cho nút Place Order
    private By placeOrderButton = By.xpath("//button[text()='Place Order']");

    public PlaceOrderPage clickPlaceOrderButton() {
        System.out.println("Đang click nút 'Place Order'...");
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton));
        driver.findElement(placeOrderButton).click();
        return new PlaceOrderPage(driver, wait); 
    }
 // Locator nút Delete (lấy nút đầu tiên tìm thấy)
    private By deleteLink = By.linkText("Delete");
    private By totalPrice = By.id("totalp");

    /**
     * Xóa sản phẩm đầu tiên trong giỏ
     */
    public void clickDeleteProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteLink));
        driver.findElement(deleteLink).click();
        // Chờ danh sách cập nhật (DemoBlaze dùng AJAX nên cần chờ 1 chút)
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }

    /**
     * Lấy tổng tiền hiển thị
     */
    public String getTotalPrice() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(totalPrice));
        return driver.findElement(totalPrice).getText();
    }
}