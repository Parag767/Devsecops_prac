import java.nio.file.Paths;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class HomePageTest {
    @Test
    void homePageHasTitle() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        WebDriver driver = new ChromeDriver(options);
        try {
            driver.get(Paths.get("index.html").toUri().toString());
            assertFalse(driver.getTitle().isEmpty());
        } finally {
            driver.quit();
        }
    }
}