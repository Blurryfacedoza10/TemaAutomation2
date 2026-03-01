import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class VerificareTitluTest {

    @Test
    public void verificaTitluExample() {

        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com/");

        String titlu = driver.getTitle();

        Assert.assertTrue(titlu.contains("Example"));

        driver.quit();
    }
}