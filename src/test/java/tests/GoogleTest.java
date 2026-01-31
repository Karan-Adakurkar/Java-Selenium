package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import tests.custom_exception.ExceptionWrongURL;


public class GoogleTest {

    @Test
    public void openGoogle() throws ExceptionWrongURL {
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        String expectedUrl = "https://www.google.com/";
        driver.get("https://www.amazon.com/"); //using different url will throw below exception self created

        if (!driver.getCurrentUrl().equals(expectedUrl)) {
            driver.quit();
            throw new ExceptionWrongURL("Hey Deepika, Wrong URL opened!");
        }

        driver.quit();
    }
}
