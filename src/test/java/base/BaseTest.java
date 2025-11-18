package base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions; // <-- THÊM IMPORT
import org.openqa.selenium.support.ui.WebDriverWait; // <-- THÊM IMPORT
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    protected WebDriver driver; 
    public static final int WAIT_TIME_SECONDS = 10;
    
    // Khai báo WebDriverWait ở đây để dùng chung
    protected WebDriverWait wait; 

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        // Khởi tạo wait ở đây
        wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME_SECONDS));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    // --- HÀM TIỆN ÍCH DÙNG CHUNG (REUSABLE) ---
    
    /**
     * Hàm này chờ và nhấn OK trên bất kỳ Alert nào
     */
    public void acceptAlert() {
        System.out.println("Đang chờ Alert pop-up...");
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        System.out.println("Đã nhấn OK trên Alert.");
    }
    
    /**
     * Hàm này chờ và lấy nội dung (text) của Alert
     * @return Nội dung (String) của Alert
     */
    public String getAlertText() {
        System.out.println("Đang chờ Alert pop-up...");
        wait.until(ExpectedConditions.alertIsPresent());
        return driver.switchTo().alert().getText();
    }
}