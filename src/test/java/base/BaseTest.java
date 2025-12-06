package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait; // <--- DÒNG NÀY QUAN TRỌNG ĐỂ SỬA LỖI
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait; // Khai báo biến wait
    public static final int WAIT_TIME_SECONDS = 10;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        // Khởi tạo WebDriverWait
        wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME_SECONDS));

        // URL trang web bạn muốn test (chọn 1 trong 2 dòng dưới và bỏ comment)
        // driver.get("https://demo.nopcommerce.com/"); 
        driver.get("https://automationexercise.com/");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}