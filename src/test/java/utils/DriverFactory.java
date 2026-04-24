package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;

public class DriverFactory {

    public static WebDriver driver;

    public static WebDriver initializeDriver() {
        try {
            // Read from system properties, default to "true" to run on Grid
            String grid = System.getProperty("grid", "true");

            if(grid.equalsIgnoreCase("true")) {
                org.openqa.selenium.chrome.ChromeOptions options = new org.openqa.selenium.chrome.ChromeOptions();
                driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options);
            } else {
                driver = new ChromeDriver();
            }

            driver.manage().window().maximize();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return driver;
    }
}