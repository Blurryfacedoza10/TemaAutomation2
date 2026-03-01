import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DouaTeste {

    @Test
    public void testExample() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com/");
        driver.quit();
    }

    @Test
    public void testApple() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.apple.com/");
        driver.quit();
    }
}