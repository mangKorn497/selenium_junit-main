package responsive;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class ResponsiveTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        // เปิด Browser และเข้าเว็บก่อนเริ่มทุก Test Case
        System.setProperty("webdriver.chrome.driver", "./src/chromedriver");
        driver = new ChromeDriver();
        driver.get("https://www.google.com");
    }

    @AfterEach
    void tearDown() {
        // ปิด Browser หลังจบแต่ละ Test Case
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void tc_201_desktop_layout() {
        // ทดสอบขนาดหน้าจอ Desktop
        Dimension desktop = new Dimension(1920, 1080);
        driver.manage().window().setSize(desktop);
        assertEquals(desktop, driver.manage().window().getSize());
    }

    @Test
    void tc_202_tablet_layout() {
        // ทดสอบขนาดหน้าจอ Tablet (iPad)
        Dimension tablet = new Dimension(768, 1024);
        driver.manage().window().setSize(tablet);
        assertEquals(tablet, driver.manage().window().getSize());
    }

    @Test
    void tc_203_mobile_layout() {
        // ทดสอบขนาดหน้าจอ Mobile (iPhone)
        Dimension mobile = new Dimension(375, 667);
        driver.manage().window().setSize(mobile);
        assertEquals(mobile, driver.manage().window().getSize());
    }
}
